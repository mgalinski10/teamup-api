package com.teamup.backend.domain.model.user;

public record Email(String value) {
    private static final String EMAIL_REGEX = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";

    public Email {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Email cannot be empty.");
        }

        if (!value.matches(EMAIL_REGEX)) {
            throw new IllegalArgumentException("Invalid email format.");
        }
    }
}
