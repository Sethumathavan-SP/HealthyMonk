package com.Sethu.CodeClash.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "match_requests")
@Getter
@Setter
@NoArgsConstructor
public class MatchRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "principal_id", nullable = false)
    private String principalId;

    @ManyToOne
    @JoinColumn(name = "user_name", nullable = false)
    private User user;

    @Column(name = "status", nullable = false)
    private String status;

    @Override
    public String toString() {
        return "MatchRequest{" +
                "id=" + id +
                ", principalId='" + principalId + '\'' +
//                ", user=" + user.toString() +
                ", status='" + status + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    public MatchRequest(String principalId, User user) {
        this.principalId = principalId;
        this.user = user;
    }
}
