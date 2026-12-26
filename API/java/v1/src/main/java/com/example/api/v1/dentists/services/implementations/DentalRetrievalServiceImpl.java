package com.example.api.v1.dentists.services.implementations;

import com.example.api.v1.dentists.domain.Dentist;
import com.example.api.v1.dentists.persistence.DentalRepository;
import com.example.api.v1.dentists.services.DentalRetrievalService;
import com.example.api.v1.exceptions.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class DentalRetrievalServiceImpl implements DentalRetrievalService {

    private final DentalRepository dentalRepository;

    public DentalRetrievalServiceImpl(DentalRepository dentalRepository) {
        this.dentalRepository = dentalRepository;
    }

    @Override
    public List<Dentist> getAll() {
        return dentalRepository.findAll();
    }

    @Transactional(readOnly = true)
    @Override
    public Dentist getById(String id) {
        UUID uuid = UUID.fromString(id);
        String message = "Resource not found.";
        return dentalRepository.findById(uuid)
                .stream().findFirst()
                .orElseThrow(() -> new ResourceNotFoundException(message));
    }

    @Transactional(readOnly = true)
    @Override
    public Dentist getByGdcNumber(String gdcNumber) {
        String message = "Resource not found.";
        return dentalRepository.findByGdcNumber(gdcNumber)
                .stream().findFirst()
                .orElseThrow(() -> new ResourceNotFoundException(message));
    }
}
