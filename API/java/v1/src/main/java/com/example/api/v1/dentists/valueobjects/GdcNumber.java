package com.example.api.v1.dentists.valueobjects;

import com.example.api.v1.exceptions.InvalidFormatException;
import com.example.api.v1.exceptions.RequiredDataException;
import jakarta.persistence.Embeddable;

import java.util.regex.Pattern;

@Embeddable
public record GdcNumber(String value) {

    private final static Pattern PATTERN = Pattern.compile("^\\d{6}$");

    public GdcNumber {
        if (value == null || value.isBlank()) {
            String message = "GDC number is required";
            throw new RequiredDataException(message);
        }

        var valueNormalized = value.trim();
        if (!PATTERN.matcher(valueNormalized).matches()) {
            String message = "GDC number is invalid.";
            throw new InvalidFormatException(message);
        }

        value = valueNormalized;
    }
}
