package com.example.api.v1.utils;

import com.example.api.v1.exceptions.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DuplicatedResourceException.class)
    public ProblemDetail handleDuplicatedResource(DuplicatedResourceException ex) {
        return buildProblemDetail(HttpStatus.CONFLICT, "Duplicated Resource", ex.getMessage());
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ProblemDetail handleResourceNotFound(ResourceNotFoundException ex) {
        return buildProblemDetail(HttpStatus.NOT_FOUND, "Resource Not Found", ex.getMessage());
    }

    @ExceptionHandler(RequiredDataException.class)
    public ProblemDetail handleRequiredData(RequiredDataException ex) {
        return buildProblemDetail(HttpStatus.BAD_REQUEST, "Required Data Missing", ex.getMessage());
    }

    @ExceptionHandler({InvalidFormatException.class, InvalidOptionException.class})
    public ProblemDetail handleInvalidData(RuntimeException ex) {
        return buildProblemDetail(HttpStatus.UNPROCESSABLE_CONTENT, "Validation Error", ex.getMessage());
    }

    private ProblemDetail buildProblemDetail(HttpStatus status, String title, String detail) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(status, detail);
        problemDetail.setTitle(title);
        problemDetail.setProperty("timestamp", Instant.now());
        return problemDetail;
    }
}
