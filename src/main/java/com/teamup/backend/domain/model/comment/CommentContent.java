package com.teamup.backend.domain.model.comment;

public record CommentContent(String value) {
    public CommentContent {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Comment cannot be empty.");
        }
    }
}
