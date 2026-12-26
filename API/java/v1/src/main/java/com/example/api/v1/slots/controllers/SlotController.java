package com.example.api.v1.slots.controllers;

import com.example.api.v1.slots.domain.DentalSlot;
import com.example.api.v1.slots.domain.MedicalSlot;
import com.example.api.v1.slots.dtos.SlotRegistrationRequest;
import com.example.api.v1.slots.services.SlotRegistrationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/slots")
public class SlotController {

    private final SlotRegistrationService registrationService;

    public SlotController(SlotRegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @PostMapping("/physicians")
    public ResponseEntity<MedicalSlot> registerMedicalSlot(@RequestBody SlotRegistrationRequest request) {
        var response = registrationService.registerMedicalSlot(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/dentists")
    public ResponseEntity<DentalSlot> registerDentalSlot(@RequestBody SlotRegistrationRequest request) {
        var response = registrationService.registerDentalSlot(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
