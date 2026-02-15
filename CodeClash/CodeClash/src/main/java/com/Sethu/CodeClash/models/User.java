package com.Sethu.CodeClash.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Setter
@Getter
@Entity
@Table(name = "users")
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Column (name = "email", nullable = false, unique = true)
    private String email;

    @Id
    @Column (name = "user_name", nullable = false, unique = true)
    private String userName;

    @Column (name = "password_hash", nullable = false)
    private String passwordHash;

    @Column (name = "rating", nullable = false)
    private int rating;

    @Override
    public String toString() {
        return "User{" +
                "email='" + email + '\'' +
                ", userName='" + userName + '\'' +
                ", passwordHash='" + passwordHash + '\'' +
                '}';
    }
}
