package com.Sethu.CodeClash.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class UserDetail {
    private String userName;

    @Override
    public String toString() {
        return "UserDetail{" +
                "username='" + userName + '\'' +
                '}';
    }
}