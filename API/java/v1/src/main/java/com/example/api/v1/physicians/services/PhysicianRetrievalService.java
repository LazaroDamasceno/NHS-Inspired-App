package com.example.api.v1.physicians.services;

import com.example.api.v1.physicians.domain.Physician;

import java.util.List;

public interface PhysicianRetrievalService {
    List<Physician> getAll();
    Physician getById(String id);
    Physician getByGmcNumber(String gmcNumber);
}
