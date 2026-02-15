package com.Sethu.CodeClash.Services;

import com.Sethu.CodeClash.db.MatchDAO;
import com.Sethu.CodeClash.db.TestCaseDAO;
import com.Sethu.CodeClash.db.UserDAO;
import com.Sethu.CodeClash.models.SubmissionInput;
import com.Sethu.CodeClash.models.SubmissionResponse;
import com.Sethu.CodeClash.models.User;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.security.Principal;
import java.util.List;
import java.util.Objects;

@Service
public class SubmissionService {

    private final RestTemplate restTemplate = new RestTemplate();
    private final SimpMessagingTemplate simpMessagingTemplate;

    @Autowired
    private UserDAO userDAO;

    public SubmissionService(SimpMessagingTemplate simpMessagingTemplate) {
        this.simpMessagingTemplate = simpMessagingTemplate;
    }

    public void submitCode(SubmissionInput submission, Principal principal) {

        System.out.println(submission);
        SubmissionResponse response = new SubmissionResponse();

        try {
            // Fetch all test cases for the question
            List<Object[]> testCases = TestCaseDAO.fetchInputOutputByQuestionId(submission.getQuestionId());

            String url = "https://emkc.org/api/v2/piston/execute";
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            String code = submission.getCode()
                    .replace("\\", "\\\\")
                    .replace("\"", "\\\"")
                    .replace("\n", "\\n");
            for (Object[] io : testCases) {
                String input = ((String) io[0])
                        .replace("\\", "\\\\")
                        .replace("\"", "\\\"")
                        .replace("\n", "\\n");;
                String expectedOutput = ((String) io[1])
                        .replace("\\", "\\\\")
                        .replace("\"", "\\\"")
                        .replace("\n", "\\n");;

                String body = """
                    {
                      "language": "%s",
                      "version": "%s",
                      "files": [
                        { "name": "Main.java", "content": "%s" }
                      ],
                      "stdin": "%s"
                    }
                    """.formatted(submission.getLanguage(), submission.getVersion(), code , input);
                System.out.println(body);
                HttpEntity<String> entity = new HttpEntity<>(body, headers);

                String result = restTemplate.postForObject(url, entity, String.class);
                ObjectMapper mapper = new ObjectMapper();
                JsonNode json = mapper.readTree(result);

                String stdout = json.at("/run/stdout").asText();
                String stderr = json.at("/run/stderr").asText();
                int execTime = (int) (json.at("/run/time").asDouble() * 1000); // ms
                response.setExecutionTime(execTime);

                if (!stderr.isEmpty()) {
                    response.setStatus(SubmissionResponse.Status.COMPILE_ERROR);
                    response.setError(stderr);
                    break; // stop testing further if compile error
                } else if (!stdout.trim().equals(expectedOutput.trim())) {
                    response.setStatus(SubmissionResponse.Status.FAILED);
                    SubmissionResponse.FailedTest failedTest = new SubmissionResponse.FailedTest(
                            input,
                            expectedOutput,
                            stdout
                    );
                    response.setFailedTest(failedTest);
                    break; // stop at first failed test
                } else {
                    response.setStatus(SubmissionResponse.Status.SUCCESS);
                }
                Thread.sleep(200);
            }

        } catch (Exception e) {
            response.setStatus(SubmissionResponse.Status.RUNTIME_ERROR);
            response.setError(e.getMessage());
        }

        System.out.println(response);
        simpMessagingTemplate.convertAndSendToUser(
                principal.getName(),
                "/queue/submit-response",
                response
        );

        if(response.getStatus() == SubmissionResponse.Status.SUCCESS) {
            String player2 = MatchDAO.setWinner(principal.getName());
            simpMessagingTemplate.convertAndSendToUser(
                    Objects.requireNonNull(player2),
                    "/queue/submit-response",
                    response
            );

            userDAO.updateRatings(userDAO.getUser(principal.getName()), userDAO.getUser(player2));
        }
    }



}
