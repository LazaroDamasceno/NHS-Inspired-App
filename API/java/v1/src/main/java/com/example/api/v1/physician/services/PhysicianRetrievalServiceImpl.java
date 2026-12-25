package com.example.api.v1.physician.services;

import com.example.api.v1.exceptions.ResourceNotFoundException;
import com.example.api.v1.physician.domain.Physician;
import com.example.api.v1.physician.persistence.PhysicianRepository;
import org.springframework.stereotype.Service;

import java.lang.module.ResolutionException;
import java.util.List;
import java.util.UUID;

@Service
public class PhysicianRetrievalServiceImpl implements PhysicianRetrievalService {

    private final PhysicianRepository physicianRepository;

    public PhysicianRetrievalServiceImpl(PhysicianRepository physicianRepository) {
        this.physicianRepository = physicianRepository;
    }

    @Override
    public List<Physician> getAll() {
        return physicianRepository.findAll();
    }

    @Override
    public Physician getById(String id) {
        UUID uuid = UUID.fromString(id);
        String message = "Resource not found.";
        return physicianRepository
                .findById(uuid)
                .stream()
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException(message));
    }

    @Override
    public Physician getByGmcNumber(String gmcNumber) {
        String message = "Resource not found.";
        return physicianRepository
                .findByGmcNumber(gmcNumber)
                .stream()
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException(message));
    }
}
