package com.teamup.backend.application.event.dto;

import java.util.UUID;

import com.teamup.backend.application.messaging.DomainMessage;

public record EventMessage(UUID eventId, UUID userId, ParticipationStatus status) implements DomainMessage {
    @Override
    public UUID getChannelId() {
        return eventId();
    }
}
