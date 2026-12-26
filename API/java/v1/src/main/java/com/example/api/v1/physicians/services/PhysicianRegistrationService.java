package com.example.api.v1.physicians.services;

import com.example.api.v1.physicians.domain.Physician;
import com.example.api.v1.physicians.dtos.PhysicianRegistrationRequest;

public interface PhysicianRegistrationService {
    Physician register(PhysicianRegistrationRequest request);
}
