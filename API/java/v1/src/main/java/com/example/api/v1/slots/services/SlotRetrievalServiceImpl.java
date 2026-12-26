package com.example.api.v1.slots.services;

import com.example.api.v1.exceptions.ResourceNotFoundException;
import com.example.api.v1.slots.domain.DentalSlot;
import com.example.api.v1.slots.domain.MedicalSlot;
import com.example.api.v1.slots.persistence.DentalSlotRepository;
import com.example.api.v1.slots.persistence.MedicalSlotRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class SlotRetrievalServiceImpl implements SlotRetrievalService {

    private final MedicalSlotRepository medicalSlotRepository;
    private final DentalSlotRepository dentalSlotRepository;

    public SlotRetrievalServiceImpl(
            MedicalSlotRepository medicalSlotRepository,
            DentalSlotRepository dentalSlotRepository
    ) {
        this.medicalSlotRepository = medicalSlotRepository;
        this.dentalSlotRepository = dentalSlotRepository;
    }

    @Override
    public List<MedicalSlot> getAllMedicalSlots() {
        return medicalSlotRepository.findAll();
    }

    @Transactional(readOnly = true)
    @Override
    public MedicalSlot getMedicalSlotById(String id) {
        UUID uuid = UUID.fromString(id);
        String message = "Resource not found.";
        return medicalSlotRepository.findById(uuid)
                .stream().findFirst()
                .orElseThrow(() -> new ResourceNotFoundException(message));
    }

    @Transactional(readOnly = true)
    @Override
    public List<DentalSlot> getAllDentalSlots() {
        return dentalSlotRepository.findAll();
    }

    @Transactional(readOnly = true)
    @Override
    public DentalSlot getDentalSlotById(String id) {
        UUID uuid = UUID.fromString(id);
        String message = "Resource not found.";
        return dentalSlotRepository.findById(uuid)
                .stream().findFirst()
                .orElseThrow(() -> new ResourceNotFoundException(message));
    }
}
