package com.example.api.v1.physicians.valueobjects;

import com.example.api.v1.exceptions.InvalidFormatException;
import com.example.api.v1.exceptions.RequiredDataException;
import jakarta.persistence.Embeddable;

import java.util.regex.Pattern;

@Embeddable
public record GmcNumber(String value) {

    private static final Pattern PATTERN = Pattern.compile("^\\d{7}$");

    public GmcNumber {
        if (value == null || value.isBlank()) {
            String message = "GMC number is required.";
            throw new RequiredDataException(message);
        }

        var valueNormalized = value.trim();
        if (!PATTERN.matcher(valueNormalized).matches()) {
            String message = "GMC number is invalid";
            throw new InvalidFormatException(message);
        }

        value = valueNormalized;
    }
}
