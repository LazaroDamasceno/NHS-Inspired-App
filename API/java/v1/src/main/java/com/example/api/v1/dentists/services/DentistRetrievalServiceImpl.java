package com.example.api.v1.dentists.services;

import com.example.api.v1.dentists.domain.Dentist;
import com.example.api.v1.dentists.persistence.DentistRepository;
import com.example.api.v1.exceptions.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class DentistRetrievalServiceImpl implements DentistRetrievalService {

    private final DentistRepository dentistRepository;

    public DentistRetrievalServiceImpl(DentistRepository dentistRepository) {
        this.dentistRepository = dentistRepository;
    }

    @Override
    public List<Dentist> getAll() {
        return dentistRepository.findAll();
    }

    @Override
    public Dentist getById(String id) {
        UUID uuid = UUID.fromString(id);
        String message = "Resource not found.";
        return dentistRepository.findById(uuid)
                .stream().findFirst()
                .orElseThrow(() -> new ResourceNotFoundException(message));
    }

    @Override
    public Dentist getByGdcNumber(String gdcNumber) {
        String message = "Resource not found.";
        return dentistRepository.findByGdcNumber(gdcNumber)
                .stream().findFirst()
                .orElseThrow(() -> new ResourceNotFoundException(message));
    }
}
