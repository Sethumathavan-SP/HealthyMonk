package com.Sethu.CodeClash.Controller;

import com.Sethu.CodeClash.Services.SubmissionService;
import com.Sethu.CodeClash.db.MatchDAO;
import com.Sethu.CodeClash.db.TestCaseDAO;
import com.Sethu.CodeClash.models.User;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.Sethu.CodeClash.models.SubmissionInput;
import com.Sethu.CodeClash.models.SubmissionResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.client.RestTemplate;

import java.security.Principal;
import java.util.List;
import java.util.Objects;

@Controller
public class MatchController {

    @Autowired
    SubmissionService submissionService;

    @MessageMapping("/submit")
    public void submitCode(SubmissionInput submission, Principal principal) {
        submissionService.submitCode(submission,principal);
    }



}
