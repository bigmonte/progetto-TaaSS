package com.microservices.packageservice.exception;

public class SuccessException extends RuntimeException {
    private final String message;

    public SuccessException(String message) {
        this.message = message;
    }

    @Override
    public String getMessage() {
        return message;
    }
}
