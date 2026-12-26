package com.example.api.v1.exceptions;

public class PastActionException extends RuntimeException {
    public PastActionException(String message) {
        super(message);
    }
}
