package com.teamup.backend.application.event.mapper;

import com.teamup.backend.application.event.dto.EventDto;
import com.teamup.backend.application.event.dto.ParticipantDto;
import com.teamup.backend.domain.model.event.Event;

public class EventMapper {
    public EventMapper() {}

    public static EventDto toDto(Event event) {
        return new EventDto(
                event.getId().value(),
                event.getTitle().value(),
                event.getDescription().value(),
                event.getSport().toString(),
                event.getEventDataRange().startTime(),
                event.getEventDataRange().endTime(),
                event.getStatus().toString(),
                event.getPlayersLimit().value(),
                event.getFacilityId().value(),
                event.getHostId().value(),
                event.getParticipants().stream()
                        .map(p -> new ParticipantDto(
                                p.id().value(),
                                p.firstName().value(),
                                p.lastName().value(),
                                p.avatarUrl()))
                        .toList());
    }

    public static EventDto toDomain(EventDto dto) {
        throw new UnsupportedOperationException("NYI");
    }
}
