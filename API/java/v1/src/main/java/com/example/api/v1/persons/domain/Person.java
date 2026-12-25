package com.example.api.v1.persons.domain;

import com.example.api.v1.persons.valueobjects.*;
import jakarta.persistence.*;
import org.hibernate.annotations.Audited;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "persons")
@Audited
public class Person {

    @Id
    private UUID id;

    @Embedded
    @AttributeOverride(name = "firstName", column = @Column(name = "first_name", nullable = false))
    @AttributeOverride(name = "middleName", column = @Column(name = "middle_name"))
    @AttributeOverride(name = "lastName", column = @Column(name = "last_name", nullable = false))
    private FullName fullName;

    @Embedded
    @AttributeOverride(name = "value", column = @Column(name = "identifier", nullable = false, unique = true))
    private Identifier identifier;

    @Embedded
    @AttributeOverride(name = "value", column = @Column(name = "email", nullable = false, unique = true))
    private Email email;

    @Column(name = "birth_date", nullable = false)
    private LocalDate birthDate;

    @Embedded
    @AttributeOverride(name = "value", column = @Column(name = "phone_number", nullable = false))
    private PhoneNumber phoneNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Gender gender;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    protected Person() {}

    private Person(
            UUID id,
            FullName fullName,
            Identifier identifier,
            Email email,
            LocalDate birthDate,
            PhoneNumber phoneNumber,
            Gender gender,
            Instant createdAt
    ) {
        this.id = id;
        this.fullName = fullName;
        this.identifier = identifier;
        this.email = email;
        this.birthDate = birthDate;
        this.phoneNumber = phoneNumber;
        this.gender = gender;
        this.createdAt = createdAt;
    }

    public static Person create(
            FullName fullName,
            Identifier identifier,
            Email email,
            LocalDate birthDate,
            PhoneNumber phoneNumber,
            Gender gender
    ) {
        return new Person(
                UUID.randomUUID(),
                fullName,
                identifier,
                email,
                birthDate,
                phoneNumber,
                gender,
                Instant.now(Clock.systemUTC())
        );
    }

    public UUID getId() {
        return id;
    }

    public FullName getFullName() {
        return fullName;
    }

    public Identifier getIdentifier() {
        return identifier;
    }

    public Email getEmail() {
        return email;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public PhoneNumber getPhoneNumber() {
        return phoneNumber;
    }

    public Gender getGender() {
        return gender;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
