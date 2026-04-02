package com.teamup.backend.domain.model.event;

public record EventTitle(String value) {
    public EventTitle {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Event title cannot be empty.");
        }
    }
}
