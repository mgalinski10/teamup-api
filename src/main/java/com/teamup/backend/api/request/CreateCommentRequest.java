package com.teamup.backend.api.request;

import java.util.UUID;

public record CreateCommentRequest(String content, UUID eventId) {}
