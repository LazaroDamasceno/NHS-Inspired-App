package com.example.api.v1.slots.services;

import com.example.api.v1.slots.domain.DentalSlot;
import com.example.api.v1.slots.domain.MedicalSlot;

import java.util.List;

public interface SlotRetrievalService {
    List<MedicalSlot> getAllMedicalSlots();
    /*List<MedicalSlot> getAllMedicalSlots(String gmcNumber);
    List<MedicalSlot> getAllMedicalSlots(String gmcNumber, String status);
    List<MedicalSlot> getAllMedicalSlots(String gmcNumber, int year);
    List<MedicalSlot> getAllMedicalSlots(String gmcNumber, int month);
    List<MedicalSlot> getAllMedicalSlots(String gmcNumber, int day);
    List<MedicalSlot> getAllMedicalSlots(String gmcNumber, int day, int month);
    List<MedicalSlot> getAllMedicalSlots(String gmcNumber, int month, int year);
    List<MedicalSlot> getAllMedicalSlots(String gmcNumber, LocalDate date);
    List<MedicalSlot> getAllMedicalSlots(String gmcNumber, int year, String status);
    List<MedicalSlot> getAllMedicalSlots(String gmcNumber, int month, String status);
    List<MedicalSlot> getAllMedicalSlots(String gmcNumber, int day, String status);
    List<MedicalSlot> getAllMedicalSlots(String gmcNumber, int day, int month, String status);
    List<MedicalSlot> getAllMedicalSlots(String gmcNumber, int month, int year, String status);
    List<MedicalSlot> getAllMedicalSlots(String gmcNumber, LocalDate date, String status);*/
    MedicalSlot getMedicalSlotById(String id);

    List<DentalSlot> getAllDentalSlots();
    DentalSlot getDentalSlotById(String id);
}
