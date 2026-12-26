package com.example.api.v1.utils;

import com.example.api.v1.exceptions.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({
            InvalidFormatException.class,
            InvalidOptionException.class,
            RequiredDataException.class,
    })
    ProblemDetail code400(RuntimeException rte) {
        return ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST,
                rte.getMessage()
        );
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    ProblemDetail code404(RuntimeException rte) {
        return ProblemDetail.forStatusAndDetail(
                HttpStatus.NOT_FOUND,
                rte.getMessage()
        );
    }

    @ExceptionHandler(DuplicatedResourceException.class)
    ProblemDetail code409(RuntimeException rte) {
        return ProblemDetail.forStatusAndDetail(
                HttpStatus.CONFLICT,
                rte.getMessage()
        );
    }

    @ExceptionHandler({
            InvalidFormatException.class,
            InvalidOptionException.class
    })
    ProblemDetail code422(RuntimeException rte) {
        return ProblemDetail.forStatusAndDetail(
                HttpStatus.UNPROCESSABLE_CONTENT,
                rte.getMessage()
        );
    }
}
