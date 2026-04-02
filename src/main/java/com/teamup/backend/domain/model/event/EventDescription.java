package com.teamup.backend.domain.model.event;

public record EventDescription(String value) {
    public EventDescription {
        if (value != null && value.length() > 256) {
            throw new IllegalArgumentException("Event description cannot exceed 256 characters.");
        }
    }
}
