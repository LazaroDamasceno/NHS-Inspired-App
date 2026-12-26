package com.example.api.v1.dentists.services;

import com.example.api.v1.dentists.domain.Dentist;
import com.example.api.v1.dentists.dtos.DentalRegistrationRequest;

public interface DentalRegistrationService {
    Dentist register(DentalRegistrationRequest request);
}
