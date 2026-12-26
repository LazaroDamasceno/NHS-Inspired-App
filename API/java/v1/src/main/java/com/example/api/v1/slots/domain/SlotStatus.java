package com.example.api.v1.slots.domain;

import com.example.api.v1.exceptions.InvalidOptionException;
import com.example.api.v1.exceptions.RequiredDataException;

import java.util.Arrays;

public enum SlotStatus {

    AVAILABLE("Available"),
    UNAVAILABLE("Unavailable"),
    RESERVED("Reserved"),
    CLOSED("Closed");

    private final String value;

    SlotStatus(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static SlotStatus valueFrom(String status) {
        if (status == null || status.isBlank()) {
            String message = "Slot status is required.";
            throw new RequiredDataException(message);
        }

        String message = "Invalid status option provided.";
        return Arrays.stream(values())
                .filter(s -> s.getValue().equalsIgnoreCase(status))
                .findFirst()
                .orElseThrow(() -> new InvalidOptionException(message));
    }
}
