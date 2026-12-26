package com.example.api.v1.slots.persistence;

import com.example.api.v1.slots.domain.DentalSlot;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DentalSlotRepository extends JpaRepository<DentalSlot, UUID> {
}
