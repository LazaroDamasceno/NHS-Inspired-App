package com.example.api.v1.slots.domain;

import com.example.api.v1.dentists.domain.Dentist;
import jakarta.persistence.*;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "dental_slot")
public class DentalSlot extends Slot {

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "dentist_id")
    private Dentist dentist;

    public DentalSlot() {}

    private DentalSlot(
            UUID id,
            LocalDateTime scheduledAt,
            SlotStatus slotStatus,
            Instant modifiedAt,
            Instant createdAt,
            Dentist dentist
    ) {
        super(id, scheduledAt, slotStatus, modifiedAt, createdAt);
        this.dentist = dentist;
    }

    public static DentalSlot create(
            LocalDateTime scheduledAt,
            Dentist dentist
    ) {
        return new DentalSlot(
                UUID.randomUUID(),
                scheduledAt,
                SlotStatus.RESERVED,
                null,
                Instant.now(),
                dentist
        );
    }

    public Dentist getDentist() {
        return dentist;
    }
}
