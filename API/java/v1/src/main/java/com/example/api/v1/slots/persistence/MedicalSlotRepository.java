package com.example.api.v1.slots.persistence;

import com.example.api.v1.slots.domain.MedicalSlot;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface MedicalSlotRepository extends JpaRepository<MedicalSlot, UUID> {
}
