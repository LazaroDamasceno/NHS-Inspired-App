package com.example.api.v1.physician.services;

import com.example.api.v1.physician.domain.Physician;
import com.example.api.v1.physician.dtos.PhysicianRegistrationRequest;

public interface PhysicianRegistrationService {
    Physician register(PhysicianRegistrationRequest request);
}
