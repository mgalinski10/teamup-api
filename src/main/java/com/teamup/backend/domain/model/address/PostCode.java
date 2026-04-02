package com.teamup.backend.domain.model.address;

public record PostCode(String value) {
    private static final String POST_CODE_REGEX = "^\\d{2}-\\d{3}$";

    public PostCode {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Post code cannot be empty.");
        }

        if (!value.matches(POST_CODE_REGEX)) {
            throw new IllegalArgumentException("Invalid postcode format. Expected: XX-XXX");
        }
    }
}
