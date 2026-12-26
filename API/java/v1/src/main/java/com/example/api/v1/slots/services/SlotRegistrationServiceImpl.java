package com.example.api.v1.slots.services;

import com.example.api.v1.dentists.domain.Dentist;
import com.example.api.v1.dentists.services.DentalRetrievalService;
import com.example.api.v1.exceptions.DuplicatedResourceException;
import com.example.api.v1.exceptions.PastActionException;
import com.example.api.v1.physicians.domain.Physician;
import com.example.api.v1.physicians.services.MedicalRetrievalService;
import com.example.api.v1.slots.domain.DentalSlot;
import com.example.api.v1.slots.domain.MedicalSlot;
import com.example.api.v1.slots.dtos.SlotRegistrationRequest;
import com.example.api.v1.slots.persistence.DentalSlotRepository;
import com.example.api.v1.slots.persistence.MedicalSlotRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class SlotRegistrationServiceImpl implements SlotRegistrationService {

    private final MedicalSlotRepository medicalSlotRepository;
    private final DentalSlotRepository dentalSlotRepository;
    private final MedicalRetrievalService medicalRetrievalService;
    private final DentalRetrievalService dentalRetrievalService;

    public SlotRegistrationServiceImpl(
            MedicalSlotRepository medicalSlotRepository,
            DentalSlotRepository dentalSlotRepository,
            MedicalRetrievalService medicalRetrievalService,
            DentalRetrievalService dentalRetrievalService
    ) {
        this.medicalSlotRepository = medicalSlotRepository;
        this.dentalSlotRepository = dentalSlotRepository;
        this.medicalRetrievalService = medicalRetrievalService;
        this.dentalRetrievalService = dentalRetrievalService;
    }

    @Transactional
    @Override
    public MedicalSlot registerMedicalSlot(SlotRegistrationRequest request) {
        handleDuplicatedMedicalSlot(request.professionalNumber(), request.scheduledAt());
        handlePastDateTime(request.scheduledAt());

        Physician foundPhysician = medicalRetrievalService.getByGmcNumber(request.professionalNumber());
        MedicalSlot newSlot = MedicalSlot.create(
                request.scheduledAt(),
                foundPhysician
        );
        return medicalSlotRepository.save(newSlot);
    }

    @Transactional
    @Override
    public DentalSlot registerDentalSlot(SlotRegistrationRequest request) {
        handleDuplicatedDentalSlot(request.professionalNumber(), request.scheduledAt());
        handlePastDateTime(request.scheduledAt());

        Dentist foundDentist = dentalRetrievalService.getByGdcNumber(request.professionalNumber());
        DentalSlot newSlot = DentalSlot.create(
                request.scheduledAt(),
                foundDentist
        );
        return dentalSlotRepository.save(newSlot);
    }

    private void handleDuplicatedMedicalSlot(String gmcNumber, LocalDateTime scheduledAt) {
        var foundSlot = medicalSlotRepository.findActiveSlotByPhysicianAndScheduledAt(gmcNumber, scheduledAt);
        if (foundSlot.isPresent()) {
            String message = "There's a currently active slot with the same physician and schedule date time";
            throw new DuplicatedResourceException(message);
        }
    }

    private void handleDuplicatedDentalSlot(String gdcNumber, LocalDateTime scheduledAt) {
        var foundSlot = dentalSlotRepository.findActiveSlotByDentistAndScheduledAt(gdcNumber, scheduledAt);
        if (foundSlot.isPresent()) {
            String message = "There's a currently active slot with the same dentist and schedule date time";
            throw new DuplicatedResourceException(message);
        }
    }

    private void handlePastDateTime(LocalDateTime scheduledAt) {
        LocalDateTime now = LocalDateTime.now();
        if (now.isBefore(scheduledAt)) {
            String message = "The schedule date time cannot be on the past.";
            throw new PastActionException(message);
        }
    }
}
