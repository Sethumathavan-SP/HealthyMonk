package com.Sethu.CodeClash.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class Leaderboard {
    int rank;
    String serName;
    int rating;
}
