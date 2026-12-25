package com.example.api.v1.persons.valueobjects;

import com.example.api.v1.exceptions.InvalidFormatException;
import com.example.api.v1.exceptions.RequiredDataException;
import jakarta.persistence.Embeddable;

import java.util.Locale;
import java.util.regex.Pattern;

@Embeddable
public record Identifier(String value) {

    private static final Pattern PATTERN = Pattern.compile("^[A-Z]]{2}\\d{6}[A-Z]$");

    public Identifier {
        if (value == null || value.isBlank()) {
            String message = "Identifier is required.";
            throw new RequiredDataException(message);
        }

        var valueNormalized = value.trim().toUpperCase(Locale.ROOT);
        if (!PATTERN.matcher(valueNormalized).matches()) {
            String message = "Identifier is invalid";
            throw new InvalidFormatException(message);
        }

        value = valueNormalized;
    }
}
