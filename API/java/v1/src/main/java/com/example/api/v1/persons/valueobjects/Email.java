package com.example.api.v1.persons.valueobjects;

import com.example.api.v1.exceptions.InvalidFormatException;
import com.example.api.v1.exceptions.RequiredDataException;
import jakarta.persistence.Embeddable;

import java.util.Locale;
import java.util.regex.Pattern;

@Embeddable
public record Email(String value) {

    private static final Pattern PATTERN = Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    public Email {
        if (value == null || value.isBlank()) {
            String message = "Email is required.";
            throw new RequiredDataException(message);
        }

        var valueNormalized = value.trim().toLowerCase(Locale.ROOT);
        if (!PATTERN.matcher(valueNormalized).matches()) {
            String message = "Email is invalid";
            throw new InvalidFormatException(message);
        }

        value = valueNormalized;
    }
}
