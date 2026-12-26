package com.example.api.v1.slots.services;

import com.example.api.v1.slots.domain.DentalSlot;
import com.example.api.v1.slots.domain.MedicalSlot;
import com.example.api.v1.slots.dtos.SlotRegistrationRequest;

public interface SlotRegistrationService {
    MedicalSlot registerMedicalSlot(SlotRegistrationRequest request);
    DentalSlot registerDentalSlot(SlotRegistrationRequest request);
}
