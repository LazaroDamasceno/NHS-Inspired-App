package com.example.api.v1.dentists.services;

import com.example.api.v1.dentists.domain.Dentist;

import java.util.List;

public interface DentalRetrievalService {
    List<Dentist> getAll();
    Dentist getById(String id);
    Dentist getByGdcNumber(String gdcNumber);
}
