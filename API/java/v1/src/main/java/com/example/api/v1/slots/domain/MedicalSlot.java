package com.example.api.v1.slots.domain;

import com.example.api.v1.Status;
import com.example.api.v1.physicians.domain.Physician;
import jakarta.persistence.*;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "medical_slot")
public class MedicalSlot extends BaseSlot {

    @ManyToOne
    @JoinColumn(name = "physician_id")
    private Physician physician;

    public MedicalSlot() {}

    private MedicalSlot(
            UUID id,
            LocalDateTime scheduledAt,
            Status status,
            Instant modifiedAt,
            Instant createdAt,
            Physician physician
    ) {
        super(id, scheduledAt, status, modifiedAt, createdAt);
        this.physician = physician;
    }

    public static MedicalSlot create(
            LocalDateTime scheduledAt,
            Physician physician
    ) {
        return new MedicalSlot(
                UUID.randomUUID(),
                scheduledAt,
                Status.SCHEDULED,
                null,
                Instant.now(),
                physician
        );
    }

    public Physician getPhysician() {
        return physician;
    }
}
