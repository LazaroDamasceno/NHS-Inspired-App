package com.example.api.v1.dentists.persistence;

import com.example.api.v1.dentists.domain.Dentist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface DentistRepository extends JpaRepository<Dentist, UUID> {

    @Query("SELECT d FROM Dentist d WHERE d.gdcNumber.value = :gcdNumber")
    Optional<Dentist> findByGdcNumber(@Param("gdcNumber") String gdcNumber);
}
