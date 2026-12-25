package com.example.api.v1.persons;

import com.example.api.v1.persons.domain.Person;

public interface PersonRegistrationService {
    Person register(PersonRegistrationRequest request);
}
