package com.Sethu.CodeClash.models;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class LoginResponse {
    private boolean success;
    private String message;
    private UserDTO user;

    public LoginResponse(boolean success, String message, UserDTO user) {
        this.success = success;
        this.message = message;
        this.user = user;
    }

}