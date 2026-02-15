package com.Sethu.CodeClash.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SubmissionResponse {
    private int submissionId;
    private Status status;
    private int executionTime;
    private String error;
    private FailedTest failedTest;

    @Override
    public String toString() {
        return "SubmissionResponse{" +
                "submissionId=" + submissionId +
                ", status=" + status +
                ", executionTime=" + executionTime +
                ", error='" + error + '\'' +
                ", failedTest=" + failedTest +
                '}';
    }

    public enum Status {
        SUCCESS,
        FAILED,
        COMPILE_ERROR,
        RUNTIME_ERROR,
        TIMEOUT
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class FailedTest {
        private String input;

        @Override
        public String toString() {
            return "FailedTest{" +
                    "input='" + input + '\'' +
                    ", expected='" + expected + '\'' +
                    ", output='" + output + '\'' +
                    '}';
        }

        private String expected;
        private String output;
    }
}
