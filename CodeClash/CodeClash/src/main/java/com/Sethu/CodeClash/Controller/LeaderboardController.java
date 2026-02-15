package com.Sethu.CodeClash.Controller;

import com.Sethu.CodeClash.db.UserDAO;
import com.Sethu.CodeClash.models.Leaderboard;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class LeaderboardController {

    @Autowired
    private UserDAO userDAO;

    @GetMapping("/leaderboard")
    public List<Leaderboard> leaderboard() {
        return userDAO.getLeaderBoard();
    }
}
