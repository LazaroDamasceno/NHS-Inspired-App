package com.example.api.v1.dentists.controllers;

import com.example.api.v1.dentists.domain.Dentist;
import com.example.api.v1.dentists.dtos.DentistRegistrationRequest;
import com.example.api.v1.dentists.services.DentistRegistrationService;
import com.example.api.v1.dentists.services.DentistRetrievalService;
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

    @PostMapping
    public ResponseEntity<Dentist> register(@RequestBody DentistRegistrationRequest request) {
        var response = registrationService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public List<Dentist> getAll() {
        return retrievalService.getAll();
    }

    @GetMapping("all-by/{id}")
    public Dentist getById(@PathVariable String id) {
        return retrievalService.getById(id);
    }

    @GetMapping("all-by/{gdcNumber}")
    public Dentist getByGdcNumber(@PathVariable String gdcNumber) {
        return retrievalService.getByGdcNumber(gdcNumber);
    }
}
