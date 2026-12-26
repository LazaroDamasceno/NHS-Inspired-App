package com.example.api.v1.slots.persistence;

import com.example.api.v1.slots.domain.DentalSlot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

public interface DentalSlotRepository extends JpaRepository<DentalSlot, UUID> {

    @Query("""
            SELECT ms
            FROM DentalSlot ms
            WHERE ms.dentist.gdcNumber = :gdcNumber
                AND ms.scheduledAt = :scheduledAt
                AND ms.slotStatus = "RESERVED"
    """)
    Optional<DentalSlot> findActiveSlotByDentistAndScheduledAt(
            @Param("gdcNumber") String gdcNumber,
            @Param("scheduledAt") LocalDateTime scheduledAt
    );
}
