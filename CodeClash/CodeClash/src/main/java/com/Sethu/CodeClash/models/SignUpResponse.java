package com.Sethu.CodeClash.models;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class SignUpResponse {
    private boolean success;
    private String message;

    public SignUpResponse(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

}
