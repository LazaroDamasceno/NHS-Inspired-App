package com.example.api.v1.physician.services;

import com.example.api.v1.persons.domain.Person;
import com.example.api.v1.persons.services.PersonRegistrationService;
import com.example.api.v1.physician.domain.Physician;
import com.example.api.v1.physician.dtos.PhysicianRegistrationRequest;
import com.example.api.v1.physician.persistence.PhysicianRepository;
import com.example.api.v1.physician.valueobjects.GmcNumber;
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

        Physician newPhysician = Physician.create(
                savedPerson,
                new GmcNumber(request.gmcNumber())
        );
        return physicianRepository.save(newPhysician);
    }
}
