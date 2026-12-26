package com.example.api.v1.dentists.services;

import com.example.api.v1.dentists.domain.Dentist;
import com.example.api.v1.dentists.dtos.DentistRegistrationRequest;
import com.example.api.v1.dentists.persistence.DentistRepository;
import com.example.api.v1.dentists.valueobjects.GdcNumber;
import com.example.api.v1.exceptions.DuplicatedResourceException;
import com.example.api.v1.persons.domain.Person;
import com.example.api.v1.persons.services.PersonRegistrationService;
import org.springframework.stereotype.Service;

@Service
public class DentistRegistrationServiceImpl implements DentistRegistrationService {

    private final DentistRepository dentistRepository;
    private final PersonRegistrationService personRegistrationService;

    public DentistRegistrationServiceImpl(
            DentistRepository dentistRepository,
            PersonRegistrationService personRegistrationService
    ) {
        this.dentistRepository = dentistRepository;
        this.personRegistrationService = personRegistrationService;
    }

    @Override
    public Dentist register(DentistRegistrationRequest request) {
        Person savedPerson = personRegistrationService.register(request.personRegistrationRequest());

        handleDuplicatedGdcNumber(request.gdcNumber());

        Dentist newDentist = Dentist.create(
                savedPerson,
                new GdcNumber(request.gdcNumber())
        );
        return dentistRepository.save(newDentist);
    }

    private void handleDuplicatedGdcNumber(String gdcNumber) {
        var foundDentist = dentistRepository.findByGdcNumber(gdcNumber);
        if (foundDentist.isPresent()) {
            String message = "Provided GDC number is currently in use.";
            throw new DuplicatedResourceException(message);
        }
    }
}
