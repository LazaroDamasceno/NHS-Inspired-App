package com.example.api.v1.physician.controllers;

import com.example.api.v1.physician.domain.Physician;
import com.example.api.v1.physician.dtos.PhysicianRegistrationRequest;
import com.example.api.v1.physician.services.PhysicianRegistrationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/physicians")
public class PhysicianController {

    private final PhysicianRegistrationService registrationService;

    public PhysicianController(PhysicianRegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @PostMapping
    ResponseEntity<Physician> register(@RequestBody PhysicianRegistrationRequest request) {
        var response = registrationService.register(request);
        return ResponseEntity.ok(response);
    }
}
