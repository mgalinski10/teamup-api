package com.teamup.backend.application.comment.dto;

import java.util.UUID;

public record CommentDto(UUID id, String content, UUID authorId, UUID eventId) {}
