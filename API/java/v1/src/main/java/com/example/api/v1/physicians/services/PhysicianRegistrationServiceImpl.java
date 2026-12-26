package com.example.api.v1.physicians.services;

import com.example.api.v1.exceptions.DuplicatedResourceException;
import com.example.api.v1.persons.domain.Person;
import com.example.api.v1.persons.services.PersonRegistrationService;
import com.example.api.v1.physicians.domain.Physician;
import com.example.api.v1.physicians.dtos.PhysicianRegistrationRequest;
import com.example.api.v1.physicians.persistence.PhysicianRepository;
import com.example.api.v1.physicians.valueobjects.GmcNumber;
import org.springframework.stereotype.Service;

@Service
public class PhysicianRegistrationServiceImpl implements PhysicianRegistrationService {

    private final PersonRegistrationService personRegistrationService;
    private final PhysicianRepository physicianRepository;

    public PhysicianRegistrationServiceImpl(
            PersonRegistrationService personRegistrationService,
            PhysicianRepository physicianRepository
    ) {
        this.personRegistrationService = personRegistrationService;
        this.physicianRepository = physicianRepository;
    }

    @Override
    public Physician register(PhysicianRegistrationRequest request) {
        Person savedPerson = personRegistrationService.register(request.personRegistrationRequest());

        handleDuplicatedGdcNumber(request.gmcNumber());

        Physician newPhysician = Physician.create(
                savedPerson,
                new GmcNumber(request.gmcNumber())
        );
        return physicianRepository.save(newPhysician);
    }

    private void handleDuplicatedGdcNumber(String gdcNumber) {
        var foundPhysician = physicianRepository.findByGmcNumber(gdcNumber);
        if (foundPhysician.isPresent()) {
            String message = "Provided GMC number is currently in use.";
            throw new DuplicatedResourceException(message);
        }
    }
}
