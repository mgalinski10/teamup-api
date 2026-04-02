package com.teamup.backend.domain.model.common;

public record LastName(String value) {
    public LastName {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Last name cannot be empty.");
        }

        if (!Character.isUpperCase(value.charAt(0))) {
            throw new IllegalArgumentException("First character must be uppercase.");
        }
    }
}
