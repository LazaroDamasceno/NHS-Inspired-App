package com.example.api.v1.physicians.controllers;

import com.example.api.v1.physicians.domain.Physician;
import com.example.api.v1.physicians.dtos.PhysicianRegistrationRequest;
import com.example.api.v1.physicians.services.PhysicianRegistrationService;
import com.example.api.v1.physicians.services.PhysicianRetrievalService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/physicians")
public class PhysicianController {

    private final PhysicianRegistrationService registrationService;
    private final PhysicianRetrievalService retrievalService;

    public PhysicianController(
            PhysicianRegistrationService registrationService,
            PhysicianRetrievalService retrievalService
    ) {
        this.registrationService = registrationService;
        this.retrievalService = retrievalService;
    }

    @Operation(
            summary = "Registers a new physician.",
            tags = "POST"
    )
    @PostMapping
    public ResponseEntity<Physician> register(@RequestBody PhysicianRegistrationRequest request) {
        var response = registrationService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(
            summary = "Retrieves all physicians.",
            tags = "GET"
    )
    @GetMapping
    public List<Physician> getAll() {
        return retrievalService.getAll();
    }

    @Operation(
            summary = "Retrieves a physician by their database ID.",
            tags = "GET"
    )
    @GetMapping("all-by/{id}")
    public Physician getById(@PathVariable String id) {
        return retrievalService.getById(id);
    }

    @Operation(
            summary = "Retrieves a physician by their GMC number.",
            tags = "GET"
    )
    @GetMapping("all-by/{gmcNumber}")
    public Physician getByGmcNumber(@PathVariable String gmcNumber) {
        return retrievalService.getByGmcNumber(gmcNumber);
    }
}
