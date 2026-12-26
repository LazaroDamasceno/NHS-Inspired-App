package com.example.api.v1.dentists.services;

import com.example.api.v1.dentists.domain.Dentist;
import com.example.api.v1.dentists.dtos.DentistRegistrationRequest;

public interface DentistRegistrationService {
    Dentist register(DentistRegistrationRequest request);
}
