package com.example.api.v1.persons.dtos;

import java.time.LocalDate;

public record PersonRegistrationRequest(
        String firstName,
        String middleName,
        String lastName,
        String identifier,
        String email,
        LocalDate birthDate,
        String phoneNumber,
        String gender
) {
}
