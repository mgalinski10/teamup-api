package com.teamup.backend.application.event.dto;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

public record EventDto(
        UUID id,
        String title,
        String description,
        String sport,
        OffsetDateTime startDate,
        OffsetDateTime endDate,
        String status,
        int playersLimit,
        UUID facilityId,
        UUID hostId,
        List<ParticipantDto> participants) {}
