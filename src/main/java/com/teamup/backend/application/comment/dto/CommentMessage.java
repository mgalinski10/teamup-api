package com.teamup.backend.application.comment.dto;

import java.util.UUID;

import com.teamup.backend.application.messaging.DomainMessage;

// dodać content
public record CommentMessage(UUID commentId, UUID eventId, CommentMessageType type) implements DomainMessage {
    @Override
    public UUID getChannelId() {
        return eventId();
    }
}
