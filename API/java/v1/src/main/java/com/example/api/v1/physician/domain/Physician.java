package com.example.api.v1.physician.domain;

import com.example.api.v1.persons.domain.Person;
import com.example.api.v1.physician.valueobjects.GmcNumber;
import jakarta.persistence.*;
import org.hibernate.annotations.Audited;

import java.time.Clock;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "physicians")
@Audited
public class Physician {

    @Id
    private UUID id;

    @OneToOne
    @JoinColumn(name = "id")
    @AttributeOverride(name = "person_id", column = @Column(name = "person_id", nullable = false))
    private Person person;

    @Embedded
    @AttributeOverride(
            name = "gmc_number",
            column = @Column(name = "gmc_number", nullable = false, unique = true))
    private GmcNumber gmcNumber;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;


    public Physician() {}

    private Physician(UUID id, Person person, GmcNumber gmcNumber, Instant createdAt) {
        this.id = id;
        this.person = person;
        this.gmcNumber = gmcNumber;
        this.createdAt = createdAt;
    }

    public static Physician create(Person person, GmcNumber gmcNumber) {
        return new Physician(
                UUID.randomUUID(),
                person,
                gmcNumber,
                Instant.now(Clock.systemUTC())
        );
    }

    public UUID getId() {
        return id;
    }

    public Person getPerson() {
        return person;
    }

    public GmcNumber getGmcNumber() {
        return gmcNumber;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
