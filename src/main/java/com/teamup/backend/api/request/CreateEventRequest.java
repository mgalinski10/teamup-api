package com.teamup.backend.api.request;

import java.time.OffsetDateTime;
import java.util.UUID;

public record CreateEventRequest(
        String title,
        String description,
        String sport,
        OffsetDateTime startTime,
        OffsetDateTime endTime,
        int playersLimit,
        UUID facilityId) {}
