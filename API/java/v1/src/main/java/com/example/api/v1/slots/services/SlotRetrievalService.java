package com.example.api.v1.slots.services;

import com.example.api.v1.slots.domain.DentalSlot;
import com.example.api.v1.slots.domain.MedicalSlot;

import java.util.List;

public interface SlotRetrievalService {
    List<MedicalSlot> getAllMedicalSlots();
    MedicalSlot getMedicalSlotById(String id);
    List<DentalSlot> getAllDentalSlots();
    DentalSlot getDentalSlotById(String id);
}
