package com.example.api.v1.physicians.dtos;

import com.example.api.v1.persons.dtos.PersonRegistrationRequest;

public record MedicalRegistrationRequest(
        PersonRegistrationRequest personRegistrationRequest,
        String gmcNumber
) {
}
