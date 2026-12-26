package com.example.api.v1.dentists.controllers;

import com.example.api.v1.dentists.domain.Dentist;
import com.example.api.v1.dentists.dtos.DentistRegistrationRequest;
import com.example.api.v1.dentists.services.DentistRegistrationService;
import com.example.api.v1.dentists.services.DentistRetrievalService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/dentists")
public class DentistController {

    private final DentistRegistrationService registrationService;
    private final DentistRetrievalService retrievalService;

    public DentistController(
            DentistRegistrationService registrationService,
            DentistRetrievalService retrievalService
    ) {
        this.registrationService = registrationService;
        this.retrievalService = retrievalService;
    }

    @Operation(
            summary = "Registers a new dentist.",
            tags = "POST"
    )
    @PostMapping
    public ResponseEntity<Dentist> register(@RequestBody DentistRegistrationRequest request) {
        var response = registrationService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(
            summary = "Retrieves all dentists.",
            tags = "GET"
    )
    @GetMapping
    public List<Dentist> getAll() {
        return retrievalService.getAll();
    }

    @Operation(
            summary = "Retrieves a dentists by their database ID.",
            tags = "GET"
    )
    @GetMapping("all-by/{id}")
    public Dentist getById(@PathVariable String id) {
        return retrievalService.getById(id);
    }

    @Operation(
            summary = "Retrieves a dentists by their GMC number.",
            tags = "GET"
    )
    @GetMapping("all-by/{gdcNumber}")
    public Dentist getByGdcNumber(@PathVariable String gdcNumber) {
        return retrievalService.getByGdcNumber(gdcNumber);
    }
}
