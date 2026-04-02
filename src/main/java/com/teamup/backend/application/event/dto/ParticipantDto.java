package com.teamup.backend.application.event.dto;

import java.util.UUID;

public record ParticipantDto(UUID id, String firstName, String lastName, String avatarUrl) {}
