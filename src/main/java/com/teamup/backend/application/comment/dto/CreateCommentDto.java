package com.teamup.backend.application.comment.dto;

import java.util.UUID;

public record CreateCommentDto(String content, UUID authorId, UUID eventId) {}
