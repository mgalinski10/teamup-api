package com.teamup.backend.domain.model.event;

import java.time.OffsetDateTime;

public record EventDataRange(OffsetDateTime startTime, OffsetDateTime endTime) {
    public EventDataRange {
        if (startTime.isAfter(endTime) || startTime.isEqual(endTime)) {
            throw new IllegalArgumentException("Start time must be before end time.");
        }

        if (startTime.isBefore(OffsetDateTime.now())) {
            throw new IllegalArgumentException("Event cannot start in the past.");
        }
    }
}
