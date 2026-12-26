package com.example.api.v1.physicians.services.implementations;

import com.example.api.v1.exceptions.ResourceNotFoundException;
import com.example.api.v1.physicians.domain.Physician;
import com.example.api.v1.physicians.persistence.MedicalRepository;
import com.example.api.v1.physicians.services.MedicalRetrievalService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class MedicalRetrievalServiceImpl implements MedicalRetrievalService {

    private final MedicalRepository medicalRepository;

    public MedicalRetrievalServiceImpl(MedicalRepository medicalRepository) {
        this.medicalRepository = medicalRepository;
    }

    @Override
    public List<Physician> getAll() {
        return medicalRepository.findAll();
    }

    @Transactional(readOnly = true)
    @Override
    public Physician getById(String id) {
        UUID uuid = UUID.fromString(id);
        String message = "Resource not found.";
        return medicalRepository
                .findById(uuid)
                .stream()
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException(message));
    }

    @Transactional(readOnly = true)
    @Override
    public Physician getByGmcNumber(String gmcNumber) {
        String message = "Resource not found.";
        return medicalRepository
                .findByGmcNumber(gmcNumber)
                .stream()
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException(message));
    }
}
