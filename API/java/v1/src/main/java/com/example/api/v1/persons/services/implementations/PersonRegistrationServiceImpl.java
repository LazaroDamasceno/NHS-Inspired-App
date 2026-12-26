package com.example.api.v1.persons.services.implementations;

import com.example.api.v1.exceptions.DuplicatedResourceException;
import com.example.api.v1.persons.dtos.PersonRegistrationRequest;
import com.example.api.v1.persons.domain.Person;
import com.example.api.v1.persons.persisence.PersonRepository;
import com.example.api.v1.persons.services.PersonRegistrationService;
import com.example.api.v1.persons.valueobjects.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PersonRegistrationServiceImpl implements PersonRegistrationService {

    private final PersonRepository personRepository;

    public PersonRegistrationServiceImpl(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    @Transactional
    @Override
    public Person register(PersonRegistrationRequest request) {
        handleDuplicatedIdentifier(request.identifier());
        handleDuplicatedEmail(request.email());

        Person newPerson = Person.create(
                new FullName(
                        request.firstName(),
                        request.middleName(),
                        request.lastName()
                ),
                new Identifier(request.identifier()),
                new Email(request.email()),
                request.birthDate(),
                new PhoneNumber(request.phoneNumber()),
                Gender.valueFrom(request.gender())
        );
        return personRepository.save(newPerson);
    }

    private void handleDuplicatedIdentifier(String identifier) {
        var foundPerson = personRepository.findByIdentifier(identifier);
        if (foundPerson.isPresent()) {
            String message = "Provided identifier is currently in use.";
            throw new DuplicatedResourceException(message);
        }
    }

    private void handleDuplicatedEmail(String email) {
        var foundPerson = personRepository.findByEmail(email);
        if (foundPerson.isPresent()) {
            String message = "Provided email is currently in use.";
            throw new DuplicatedResourceException(message);
        }
    }
}
