package com.teamup.backend.application.event.dto;

import java.time.OffsetDateTime;
import java.util.UUID;

public record CreateEventDto(
        String title,
        String description,
        String sport,
        OffsetDateTime startTime,
        OffsetDateTime endTime,
        UUID facilityId,
        int playersLimit) {}
