package com.example.demo.dto;

public class ApiErrorResponse {
    private String message;
    private int code;

    public String getMessage() {
        return message;
    }

    public int getCode() {

        return code;
    }

    public void setMessage(String message) {

        this.message = message;
    }

    public void setCode(int code) {

        this.code = code;
    }

    public ApiErrorResponse(String message, int code) {
        this.message = message;
        this.code = code;
    }
}
