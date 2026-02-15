package com.Sethu.CodeClash.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDateTime;

@Entity
@Table(name = "matches")
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Match {

    public Match(String player1, String player2) {

        this.player1 = player1;
        this.player2 = player2;

    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String player1;

    private String player2;

    private String winner;

    private String status = "ACTIVE";

    private LocalDateTime startedAt = LocalDateTime.now();

    private LocalDateTime endedAt;
}