package com.example.api.v1.persons.valueobjects;

import com.example.api.v1.exceptions.InvalidFormatException;
import com.example.api.v1.exceptions.RequiredDataException;
import jakarta.persistence.Embeddable;

import java.util.regex.Pattern;

@Embeddable
public record PhoneNumber(String value) {

    private static final Pattern PATTERN = Pattern.compile("^\\d{11}$");

    public PhoneNumber {
        if (value == null || value.isBlank()) {
            String message = "Phone number is required.";
            throw new RequiredDataException(message);
        }

        var valueNormalized = value.trim();
        if (!PATTERN.matcher(valueNormalized).matches()) {
            String message = "Phone number  is invalid";
            throw new InvalidFormatException(message);
        }

        value = valueNormalized;
    }
}
