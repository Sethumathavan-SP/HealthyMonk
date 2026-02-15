package com.Sethu.CodeClash.Controller;

import com.Sethu.CodeClash.Services.PairingService;
import com.Sethu.CodeClash.Services.QuestionService;
import com.Sethu.CodeClash.db.MatchDAO;
import com.Sethu.CodeClash.db.QuestionsDAO;
import com.Sethu.CodeClash.db.UserDAO;
import com.Sethu.CodeClash.models.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.security.Principal;
import java.util.List;

@Controller
public class MatchMakingController {

    private final SimpMessagingTemplate messagingTemplate;

    @Autowired
    private PairingService pairingService;

    @Autowired
    QuestionService questionService;

    @Autowired
    private UserDAO userDAO;

    public MatchMakingController(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }
    @PostMapping("/addQuestion")
    @ResponseBody
    public String addQuestion() {
        Questions q = new Questions();
        q.setTitle("Count Prime Numbers");
        q.setDescription("Given an array of integers, return the count of prime numbers in the array.");
        q.setDifficulty(Questions.Difficulty.EASY);
        q.setConstraints("1 <= length of array <= 10^5, 1 <= elements <= 10^6");
        q.setInputFormat("First line contains n, the number of elements. Second line contains n integers separated by space.");
        q.setOutputFormat("Single integer: count of prime numbers");

        TestCase t1 = new TestCase();
        t1.setInput("5\n1 2 3 4 5");
        t1.setOutput("3");
        t1.setSample(true);
        t1.setQuestion(q);

        TestCase t2 = new TestCase();
        t2.setInput("4\n6 8 9 10");
        t2.setOutput("0");
        t2.setSample(true);
        t2.setQuestion(q);

        TestCase t3 = new TestCase();
        t3.setInput("6\n11 13 17 19 23 29");
        t3.setOutput("6");
        t3.setSample(false);
        t3.setQuestion(q);

        TestCase t4 = new TestCase();
        t4.setInput("7\n4 6 7 10 11 12 13");
        t4.setOutput("3");
        t4.setSample(false);
        t4.setQuestion(q);

        q.setTestCases(List.of(t1, t2, t3, t4));

        QuestionsDAO.saveQuestion(q);

        return "Question added successfully";


    }
    @MessageMapping("/pair")
    public void pairUser(@Payload UserDetail user, Principal principal, SimpMessageHeaderAccessor headerAccessor) {

        String username = user.getUserName();
        String sessionId = principal != null ? principal.getName() : "unknown";

        System.out.println("\n[PAIR REQUEST] Username: " + username + " | Session ID: " + sessionId);

        User dbUser = userDAO.getUser(username);
        if (dbUser == null) {
            System.out.println("[PAIRING ERROR] User not found in database: " + username);
            return;
        }

        MatchRequest matched =
                pairingService.pair(
                        new MatchRequest(username, dbUser)
                );

        if (matched != null) {
            String matchedUsername = matched.getUser().getUserName();
            System.out.println("\n[MATCH FOUND] Pairing:");
            System.out.println("  User 1: " + username);
            System.out.println("  User 2: " + matchedUsername);

            User matchedDbUser = userDAO.getUser(matchedUsername);
            System.out.println("\n[SENDING MESSAGE] To user: " + username + " | Destination: /queue/pair");
            messagingTemplate.convertAndSendToUser(
                    username,
                    "/queue/pair",
                    matchedUsername
            );

            System.out.println("[SENDING MESSAGE] To user: " + matchedUsername + " | Destination: /queue/pair");
            messagingTemplate.convertAndSendToUser(
                    matchedUsername,
                    "/queue/pair",
                    username
            );


            questionService.getQuestion(username,matchedUsername);
        } else {
            System.out.println("[NO MATCH] User " + username + " is waiting in queue");
        }
    }
}