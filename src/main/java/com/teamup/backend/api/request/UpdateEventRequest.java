package com.teamup.backend.api.request;

import java.time.OffsetDateTime;

public record UpdateEventRequest(
        String title,
        String description,
        String sport,
        OffsetDateTime startDateTime,
        OffsetDateTime endDateTime,
        Integer playersLimit) {}
