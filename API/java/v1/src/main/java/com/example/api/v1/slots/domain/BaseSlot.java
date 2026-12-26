package com.example.api.v1.slots.domain;

import com.example.api.v1.Status;
import jakarta.persistence.*;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.UUID;

@MappedSuperclass
public abstract class BaseSlot {

    @Id
    protected UUID id;

    @Column(name = "scheduled_at", nullable = false)
    protected LocalDateTime scheduledAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    protected Status status;

    @Column(name = "modified_at")
    protected Instant modifiedAt;

    @Column(name = "created_at", nullable = false)
    protected Instant createdAt;

    public BaseSlot() {}

    protected BaseSlot(
            UUID id,
            LocalDateTime scheduledAt,
            Status status,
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

    public Status getStatus() {
        return status;
    }

    public Instant getModifiedAt() {
        return modifiedAt;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}