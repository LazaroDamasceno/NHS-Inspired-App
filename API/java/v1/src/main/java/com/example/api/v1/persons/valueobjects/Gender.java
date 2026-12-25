package com.example.api.v1.persons.valueobjects;

import com.example.api.v1.exceptions.InvalidOptionException;
import com.example.api.v1.exceptions.RequiredDataException;

import java.util.Arrays;

public enum Gender {

    MALE("Male"),
    FEMALE("Female");

    private final String value;

    Gender(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static Gender valueFrom(String gender) {
        if (gender == null || gender.isBlank()) {
            String message = "Gender input is required;";
            throw new RequiredDataException(message);
        }

        String message = "Option of input gender is invalid.";
        return Arrays.stream(values())
                .filter(g -> g.getValue().equalsIgnoreCase(gender))
                .findFirst()
                .orElseThrow(() -> new InvalidOptionException(message));
    }
}
