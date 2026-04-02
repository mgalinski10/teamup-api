package com.teamup.backend.domain.model.user;

public record Bio(String value) {
    public Bio {
        if (value != null && value.length() > 256) {
            throw new IllegalArgumentException("Bio cannot exceed 256 characters.");
        }
    }
}
