package com.teamup.backend.application.event.dto;

import java.time.OffsetDateTime;

public record UpdateEventDto(
        String title,
        String description,
        OffsetDateTime startDateTime,
        OffsetDateTime endDateTime,
        Integer playersLimit) {}
