package com.example.api.v1.slots.dtos;

import java.time.LocalDateTime;

public record SlotRegistrationRequest(
        String professionalNumber,
        LocalDateTime scheduledAt
) {
}
