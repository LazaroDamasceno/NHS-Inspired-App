package com.example.api.v1.slots.persistence;

import com.example.api.v1.slots.domain.MedicalSlot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

public interface MedicalSlotRepository extends JpaRepository<MedicalSlot, UUID> {

    @Query("""
            SELECT ms
            FROM MedicalSlot ms
            WHERE ms.physician.gmcNumber = :gmcNumber
                AND ms.scheduledAt = :scheduledAt
                AND ms.slotStatus = "RESERVED"
    """)
    Optional<MedicalSlot> findActiveSlotByPhysicianAndScheduledAt(
            @Param("gmcNumber") String gmcNumber,
            @Param("scheduledAt") LocalDateTime scheduledAt
    );
}
