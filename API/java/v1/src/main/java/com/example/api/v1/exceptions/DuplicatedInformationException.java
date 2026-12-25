package com.example.api.v1.exceptions;

public class DuplicatedInformationException extends RuntimeException {
    public DuplicatedInformationException(String message) {
        super(message);
    }
}
