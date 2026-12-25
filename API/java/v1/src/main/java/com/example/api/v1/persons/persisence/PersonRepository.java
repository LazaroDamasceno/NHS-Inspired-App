package com.example.api.v1.persons.persisence;

import com.example.api.v1.persons.domain.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface PersonRepository extends JpaRepository<Person, UUID> {

    @Query("SELECT p FROM Person p WHERE p.identifier.value = :identifier")
    Optional<Person> findByIdentifier(@Param("identifier") String identifier);

    @Query("SELECT p FROM Person p WHERE p.email.value = :email")
    Optional<Person> findByEmail(@Param("email") String email);
}
