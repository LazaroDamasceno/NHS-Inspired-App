package com.example.api.v1.dentists.domain;

import com.example.api.v1.dentists.valueobjects.GdcNumber;
import com.example.api.v1.persons.domain.Person;
import jakarta.persistence.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "dentists")
public class Dentist {

    @Id
    private UUID id;

    @OneToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "person_id", nullable = false, unique = true)
    private Person person;

    @Embedded
    @Column(name = "gdc_number", nullable = false, unique = true)
    private GdcNumber gdcNumber;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    public Dentist() {}

    private Dentist(UUID id, Person person, GdcNumber gdcNumber, Instant createdAt) {
        this.id = id;
        this.person = person;
        this.gdcNumber = gdcNumber;
        this.createdAt = createdAt;
    }

    public static Dentist create(Person person, GdcNumber gdcNumber) {
        return new Dentist(
                UUID.randomUUID(),
                person,
                gdcNumber,
                Instant.now()
        );
    }

    public UUID getId() {
        return id;
    }

    public Person getPerson() {
        return person;
    }

    public GdcNumber getGdcNumber() {
        return gdcNumber;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
