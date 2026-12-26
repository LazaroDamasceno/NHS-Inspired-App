package com.example.api.v1.slots.controllers;

import com.example.api.v1.slots.domain.DentalSlot;
import com.example.api.v1.slots.domain.MedicalSlot;
import com.example.api.v1.slots.dtos.SlotRegistrationRequest;
import com.example.api.v1.slots.services.SlotRegistrationService;
import com.example.api.v1.slots.services.SlotRetrievalService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/slots")
public class SlotController {

    private final SlotRegistrationService registrationService;
    private final SlotRetrievalService retrievalService;

    public SlotController(
            SlotRegistrationService registrationService,
            SlotRetrievalService retrievalService
    ) {
        this.registrationService = registrationService;
        this.retrievalService = retrievalService;
    }

    @Operation(
            summary = "Registers a new medical slot.",
            tags = "POST"
    )
    @PostMapping("/physicians")
    public ResponseEntity<MedicalSlot> registerMedicalSlot(@RequestBody SlotRegistrationRequest request) {
        var response = registrationService.registerMedicalSlot(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(
            summary = "Registers a new dental slot.",
            tags = "POST"
    )
    @PostMapping("/dentists")
    public ResponseEntity<DentalSlot> registerDentalSlot(@RequestBody SlotRegistrationRequest request) {
        var response = registrationService.registerDentalSlot(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(
            summary = "Retrieves all medical slots.",
            tags = "GET"
    )
    @GetMapping("/physicians")
    public List<MedicalSlot> getAllMedicalSlots() {
        return retrievalService.getAllMedicalSlots();
    }

    @Operation(
            summary = "Retrieves a medical slot by its database ID.",
            tags = "GET"
    )
    @GetMapping("/physicians/{id}")
    public MedicalSlot getMedicalSlotById(@PathVariable String id) {
        return retrievalService.getMedicalSlotById(id);
    }

    @Operation(
            summary = "Retrieves all dental slots.",
            tags = "GET"
    )
    @GetMapping("/dentists")
    public List<DentalSlot> getAllDentalSlots() {
        return retrievalService.getAllDentalSlots();
    }

    @Operation(
            summary = "Retrieves a dental slot by its database ID.",
            tags = "GET"
    )
    @GetMapping("/dentists/{id}")
    public DentalSlot getDentalSlotById(@PathVariable String id) {
        return retrievalService.getDentalSlotById(id);
    }
}
