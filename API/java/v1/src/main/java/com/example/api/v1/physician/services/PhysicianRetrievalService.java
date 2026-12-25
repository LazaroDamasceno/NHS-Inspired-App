package com.example.api.v1.physician.services;

import com.example.api.v1.physician.domain.Physician;

import java.util.List;

public interface PhysicianRetrievalService {
    List<Physician> getAll();
    Physician getById(String id);
    Physician getByGmcNumber(String gmcNumber);
}
