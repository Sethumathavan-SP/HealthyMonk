package com.Sethu.CodeClash.models;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class SubmissionInput {
    private int questionId;
    private String language;
    private String version;

    @Override
    public String toString() {
        return "SubmissionInput{" +
                "questionId=" + questionId +
                ", language='" + language + '\'' +
                ", code='" + code + '\'' +
                '}';
    }

    private String code;
}
