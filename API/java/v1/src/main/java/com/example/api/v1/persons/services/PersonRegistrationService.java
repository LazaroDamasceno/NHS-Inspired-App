package com.example.api.v1.persons.services;

import com.example.api.v1.persons.dtos.PersonRegistrationRequest;
import com.example.api.v1.persons.domain.Person;

public interface PersonRegistrationService {
    Person register(PersonRegistrationRequest request);
}
