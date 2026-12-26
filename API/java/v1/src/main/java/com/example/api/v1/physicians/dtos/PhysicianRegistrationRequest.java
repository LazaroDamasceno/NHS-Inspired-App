package com.example.api.v1.physicians.dtos;

import com.example.api.v1.persons.dtos.PersonRegistrationRequest;

public record PhysicianRegistrationRequest(
        PersonRegistrationRequest personRegistrationRequest,
        String gmcNumber
) {
}
