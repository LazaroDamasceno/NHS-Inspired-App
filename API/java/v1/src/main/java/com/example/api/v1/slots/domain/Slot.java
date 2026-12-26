package com.example.api.v1.slots.domain;

import jakarta.persistence.*;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.UUID;

@MappedSuperclass
public abstract class Slot {

    @Id
    protected UUID id;

    @Column(name = "scheduled_at", nullable = false)
    protected LocalDateTime scheduledAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    protected SlotStatus status;

    @Column(name = "modified_at")
    protected Instant modifiedAt;

    @Column(name = "created_at", nullable = false)
    protected Instant createdAt;

    public Slot() {}

    protected Slot(
            UUID id,
            LocalDateTime scheduledAt,
            SlotStatus status,
            Instant modifiedAt,
            Instant createdAt
    ) {
        this.id = id;
        this.scheduledAt = scheduledAt;
        this.status = status;
        this.modifiedAt = modifiedAt;
        this.createdAt = createdAt;
    }

    public UUID getId() {
        return id;
    }

    public LocalDateTime getScheduledAt() {
        return scheduledAt;
    }

    public SlotStatus getStatus() {
        return status;
    }

    public Instant getModifiedAt() {
        return modifiedAt;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}