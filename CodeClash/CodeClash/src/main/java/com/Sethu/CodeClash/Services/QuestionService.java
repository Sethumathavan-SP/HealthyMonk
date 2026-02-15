package com.Sethu.CodeClash.Services;

import com.Sethu.CodeClash.db.QuestionsDAO;
import com.Sethu.CodeClash.models.Questions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessageSendingOperations;
import org.springframework.stereotype.Service;

@Service
public class QuestionService {

    @Autowired
    private final SimpMessageSendingOperations simpleMessagingTemplate;

    public QuestionService(SimpMessageSendingOperations simpMessagingTemplate) {
        this.simpleMessagingTemplate = simpMessagingTemplate;
    }


    public void getQuestion(String player1, String player2) {

        Questions question = QuestionsDAO.getRandomQuestion();

        simpleMessagingTemplate.convertAndSendToUser(
                player1,
                "/queue/question",
                question
        );

        simpleMessagingTemplate.convertAndSendToUser(
                player2,
                "/queue/question",
                question
        );
    }
}
