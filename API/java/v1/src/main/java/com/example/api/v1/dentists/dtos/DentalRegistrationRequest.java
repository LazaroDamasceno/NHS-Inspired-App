package com.example.api.v1.dentists.dtos;

import com.example.api.v1.persons.dtos.PersonRegistrationRequest;

public record DentalRegistrationRequest(
        PersonRegistrationRequest personRegistrationRequest,
        String gdcNumber
) {
}
