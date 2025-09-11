package com.expensetracker.Exceptions;

import org.springframework.stereotype.Component;

@Component
public class ErrorResponse {
    private String errorCode;
    private String message;
    private String time;

    public ErrorResponse(String errorCode, String message, String time) {
        this.errorCode = errorCode;
        this.message = message;
        this.time = time;
    }

    // Getters & Setters
    public String getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }
}

