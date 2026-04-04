package com.microservices.userservice.exceptions;

public class InvalidCredentialsException extends RuntimeException {
    public final String message;

    public InvalidCredentialsException(String message) {
        this.message = message;
    }
    
    @Override
    public String getMessage() {
        return message;
    }
}