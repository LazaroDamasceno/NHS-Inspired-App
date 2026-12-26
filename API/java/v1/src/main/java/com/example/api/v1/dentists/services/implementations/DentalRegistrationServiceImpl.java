package com.example.api.v1.dentists.services.implementations;

import com.example.api.v1.dentists.domain.Dentist;
import com.example.api.v1.dentists.dtos.DentalRegistrationRequest;
import com.example.api.v1.dentists.persistence.DentalRepository;
import com.example.api.v1.dentists.services.DentalRegistrationService;
import com.example.api.v1.dentists.valueobjects.GdcNumber;
import com.example.api.v1.exceptions.DuplicatedResourceException;
import com.example.api.v1.persons.domain.Person;
import com.example.api.v1.persons.services.PersonRegistrationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DentalRegistrationServiceImpl implements DentalRegistrationService {

    private final DentalRepository dentalRepository;
    private final PersonRegistrationService personRegistrationService;

    public DentalRegistrationServiceImpl(
            DentalRepository dentalRepository,
            PersonRegistrationService personRegistrationService
    ) {
        this.dentalRepository = dentalRepository;
        this.personRegistrationService = personRegistrationService;
    }

    @Transactional
    @Override
    public Dentist register(DentalRegistrationRequest request) {
        Person savedPerson = personRegistrationService.register(request.personRegistrationRequest());

        handleDuplicatedGdcNumber(request.gdcNumber());

        Dentist newDentist = Dentist.create(
                savedPerson,
                new GdcNumber(request.gdcNumber())
        );
        return dentalRepository.save(newDentist);
    }

    private void handleDuplicatedGdcNumber(String gdcNumber) {
        var foundDentist = dentalRepository.findByGdcNumber(gdcNumber);
        if (foundDentist.isPresent()) {
            String message = "Provided GDC number is currently in use.";
            throw new DuplicatedResourceException(message);
        }
    }
}
