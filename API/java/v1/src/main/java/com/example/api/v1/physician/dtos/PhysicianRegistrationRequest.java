package com.example.api.v1.physician.dtos;

import com.example.api.v1.persons.dtos.PersonRegistrationRequest;

public record PhysicianRegistrationRequest(
        PersonRegistrationRequest personRegistrationRequest,
        String gmcNumber
) {
}
