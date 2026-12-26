package com.example.api.v1.physicians.services.implementations;

import com.example.api.v1.exceptions.DuplicatedResourceException;
import com.example.api.v1.persons.domain.Person;
import com.example.api.v1.persons.services.PersonRegistrationService;
import com.example.api.v1.physicians.domain.Physician;
import com.example.api.v1.physicians.dtos.MedicalRegistrationRequest;
import com.example.api.v1.physicians.persistence.MedicalRepository;
import com.example.api.v1.physicians.services.MedicalRegistrationService;
import com.example.api.v1.physicians.valueobjects.GmcNumber;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MedicalRegistrationServiceImpl implements MedicalRegistrationService {

    private final PersonRegistrationService personRegistrationService;
    private final MedicalRepository medicalRepository;

    public MedicalRegistrationServiceImpl(
            PersonRegistrationService personRegistrationService,
            MedicalRepository medicalRepository
    ) {
        this.personRegistrationService = personRegistrationService;
        this.medicalRepository = medicalRepository;
    }

    @Transactional
    @Override
    public Physician register(MedicalRegistrationRequest request) {
        Person savedPerson = personRegistrationService.register(request.personRegistrationRequest());

        handleDuplicatedGdcNumber(request.gmcNumber());

        Physician newPhysician = Physician.create(
                savedPerson,
                new GmcNumber(request.gmcNumber())
        );
        return medicalRepository.save(newPhysician);
    }

    private void handleDuplicatedGdcNumber(String gdcNumber) {
        var foundPhysician = medicalRepository.findByGmcNumber(gdcNumber);
        if (foundPhysician.isPresent()) {
            String message = "Provided GMC number is currently in use.";
            throw new DuplicatedResourceException(message);
        }
    }
}
