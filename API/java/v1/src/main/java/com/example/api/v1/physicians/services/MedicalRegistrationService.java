package com.example.api.v1.physicians.services;

import com.example.api.v1.physicians.domain.Physician;
import com.example.api.v1.physicians.dtos.MedicalRegistrationRequest;

public interface MedicalRegistrationService {
    Physician register(MedicalRegistrationRequest request);
}
