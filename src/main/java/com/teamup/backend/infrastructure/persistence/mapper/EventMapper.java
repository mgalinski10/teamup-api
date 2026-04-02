package com.teamup.backend.infrastructure.persistence.mapper;

import java.util.List;

import org.springframework.stereotype.Component;

import com.teamup.backend.domain.model.common.FirstName;
import com.teamup.backend.domain.model.common.LastName;
import com.teamup.backend.domain.model.event.*;
import com.teamup.backend.domain.model.facility.FacilityId;
import com.teamup.backend.domain.model.sport.Sport;
import com.teamup.backend.domain.model.user.UserId;
import com.teamup.backend.infrastructure.persistence.entity.EventJpaEntity;
import com.teamup.backend.infrastructure.persistence.entity.FacilityJpaEntity;
import com.teamup.backend.infrastructure.persistence.entity.ParticipantEmbeddable;

@Component
public class EventMapper {

    public EventJpaEntity toEntity(Event event) {
        FacilityJpaEntity facilityRef =
                FacilityJpaEntity.builder().id(event.getFacilityId().value()).build();

        List<ParticipantEmbeddable> participants = event.getParticipants().stream()
                .map(p -> ParticipantEmbeddable.builder()
                        .userId(p.id().value())
                        .firstName(p.firstName().value())
                        .lastName(p.lastName().value())
                        .avatarUrl(p.avatarUrl())
                        .build())
                .toList();

        return EventJpaEntity.builder()
                .id(event.getId().value())
                .title(event.getTitle().value())
                .description(event.getDescription().value())
                .sport(event.getSport().toString())
                .startTime(event.getEventDataRange().startTime())
                .endTime(event.getEventDataRange().endTime())
                .status(event.getStatus().toString())
                .playersLimit(event.getPlayersLimit().value())
                .hostId(event.getHostId().value())
                .facility(facilityRef)
                .participants(participants)
                .build();
    }

    public Event toDomain(EventJpaEntity entity) {
        List<Participant> participants = entity.getParticipants().stream()
                .map(p -> new Participant(
                        new UserId(p.getUserId()),
                        new FirstName(p.getFirstName()),
                        new LastName(p.getLastName()),
                        p.getAvatarUrl()))
                .toList();

        Participant host = participants.stream()
                .filter(p -> p.id().value().equals(entity.getHostId()))
                .findFirst()
                .orElseThrow();

        return new Event(
                new EventId(entity.getId()),
                new EventTitle(entity.getTitle()),
                new EventDescription(entity.getDescription()),
                Sport.valueOf(entity.getSport()),
                new EventDataRange(entity.getStartTime(), entity.getEndTime()),
                EventStatus.valueOf(entity.getStatus()),
                new PlayersLimit(entity.getPlayersLimit()),
                new FacilityId(entity.getFacility().getId()),
                host,
                participants);
    }
}
