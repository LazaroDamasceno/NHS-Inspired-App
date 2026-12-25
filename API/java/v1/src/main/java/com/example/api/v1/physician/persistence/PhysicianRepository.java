package com.example.api.v1.physician.persistence;

import com.example.api.v1.physician.domain.Physician;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.UUID;

public interface PhysicianRepository extends JpaRepository<Physician, UUID> {

    @Query("SELECT p FROM Physician p WHERE p.gmcNumber.value = :gmcNumber")
    Optional<Physician> findByGmcNumber(String gmcNumber);
}
