package com.example.api.v1.persons.valueobjects;

import com.example.api.v1.exceptions.RequiredDataException;
import jakarta.persistence.Embeddable;

@Embeddable
public record FullName(
        String firstName,
        String middleName,
        String lastName
) {

    public FullName {
        if (firstName == null || firstName.isBlank()) {
            String message = "First name is required.";
            throw new RequiredDataException(message);
        }

        if (lastName == null || lastName.isBlank()) {
            String message = "Last name is required.";
            throw new RequiredDataException(message);
        }

        boolean isMiddleNameNullOrBlank = middleName == null || middleName.isBlank();

        firstName = firstName.trim();
        middleName = isMiddleNameNullOrBlank? null : middleName.trim();
        lastName = lastName.trim();
    }
}
