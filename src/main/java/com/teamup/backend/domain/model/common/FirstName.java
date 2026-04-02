package com.teamup.backend.domain.model.common;

public record FirstName(String value) {
    public FirstName {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("First name cannot be empty.");
        }

        if (!Character.isUpperCase(value.charAt(0))) {
            throw new IllegalArgumentException("First character must be uppercase.");
        }
    }
}
