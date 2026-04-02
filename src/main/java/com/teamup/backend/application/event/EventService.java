package com.teamup.backend.application.event;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.support.PageableExecutionUtils;

import com.teamup.backend.application.event.dto.*;
import com.teamup.backend.application.event.exception.EventNotFoundException;
import com.teamup.backend.application.event.mapper.EventMapper;
import com.teamup.backend.application.facility.exception.FacilityNotFoundException;
import com.teamup.backend.application.messaging.MessagePublisher;
import com.teamup.backend.application.user.exception.UserNotFoundException;
import com.teamup.backend.domain.model.event.*;
import com.teamup.backend.domain.model.facility.Facility;
import com.teamup.backend.domain.model.facility.FacilityId;
import com.teamup.backend.domain.model.sport.Sport;
import com.teamup.backend.domain.model.user.User;
import com.teamup.backend.domain.model.user.UserId;
import com.teamup.backend.domain.repository.EventRepository;
import com.teamup.backend.domain.repository.FacilityRepository;
import com.teamup.backend.domain.repository.UserRepository;

public class EventService {
    private final EventRepository eventRepository;
    private final FacilityRepository facilityRepository;
    private final UserRepository userRepository;
    private final MessagePublisher messagePublisher;

    public EventService(
            EventRepository eventRepository,
            FacilityRepository facilityRepository,
            UserRepository userRepository,
            MessagePublisher messagePublisher) {
        this.eventRepository = eventRepository;
        this.facilityRepository = facilityRepository;
        this.userRepository = userRepository;
        this.messagePublisher = messagePublisher;
    }

    public EventDto createEvent(UUID hostId, CreateEventDto dto) {
        User host = userRepository.findById(new UserId(hostId)).orElseThrow(() -> new UserNotFoundException(hostId));

        Facility facility = facilityRepository
                .findById(new FacilityId(dto.facilityId()))
                .orElseThrow(() -> new FacilityNotFoundException(dto.facilityId()));

        Event event = new Event(
                new EventId(UUID.randomUUID()),
                new EventTitle(dto.title()),
                new EventDescription(dto.description()),
                Sport.valueOf(dto.sport()),
                new EventDataRange(dto.startTime(), dto.endTime()),
                new PlayersLimit(dto.playersLimit()),
                facility.getId(),
                new Participant(host.getId(), host.getFirstName(), host.getLastName(), host.getAvatarUrl()));

        eventRepository.save(event);

        return EventMapper.toDto(event);
    }

    public EventDto getById(UUID eventId) {
        return eventRepository
                .findById(new EventId(eventId))
                .map(EventMapper::toDto)
                .orElseThrow(() -> new EventNotFoundException(eventId));
    }

    /**
     * For MVP implemented in-memory filter. Can be slow with large sets of data.
     * Also, it breaks one of the DDD rule, because class is using Page<T> from springframework module.
     */
    public Page<EventDto> getAllEvents(Pageable pageable, String title, String sport, String status) {
        List<EventDto> filtered = eventRepository.findAll().stream()
                .filter(e -> title == null || e.getTitle().value().contains(title))
                .filter(e -> sport == null || e.getSport().toString().equals(sport))
                .filter(e -> status == null || e.getStatus().toString().equals(status))
                .map(EventMapper::toDto)
                .toList();

        return PageableExecutionUtils.getPage(filtered, pageable, filtered::size);
    }

    public EventDto updateEvent(UUID hostId, UUID eventId, UpdateEventDto dto) {
        Event event =
                eventRepository.findById(new EventId(eventId)).orElseThrow(() -> new EventNotFoundException(eventId));

        if (dto.title() != null) {
            event.updateEventTitle(new UserId(hostId), new EventTitle(dto.title()));
        }

        if (dto.description() != null) {
            event.updateEventDescription(new UserId(hostId), new EventDescription(dto.description()));
        }

        if (dto.startDateTime() != null || dto.endDateTime() != null) {
            OffsetDateTime start = dto.startDateTime() != null
                    ? dto.startDateTime()
                    : event.getEventDataRange().startTime();
            OffsetDateTime end = dto.endDateTime() != null
                    ? dto.endDateTime()
                    : event.getEventDataRange().endTime();
            event.updateDataRange(new UserId(hostId), new EventDataRange(start, end));
        }

        if (dto.playersLimit() != null) {
            event.updatePlayersLimit(new UserId(hostId), new PlayersLimit(dto.playersLimit()));
        }

        eventRepository.save(event);
        return EventMapper.toDto(event);
    }

    public void changeHost(UUID hostId, UUID eventId, UUID newHostId) {
        Event event =
                eventRepository.findById(new EventId(eventId)).orElseThrow(() -> new EventNotFoundException(eventId));

        Participant newHost = event.getParticipants().stream()
                .filter(p -> p.id().equals(new UserId(newHostId)))
                .findFirst()
                .orElseThrow(() -> new UserNotFoundException(newHostId));

        event.changeHost(new UserId(hostId), newHost);
        eventRepository.save(event);
    }

    public void deleteEvent(UUID hostId, UUID eventId) {
        Event event =
                eventRepository.findById(new EventId(eventId)).orElseThrow(() -> new EventNotFoundException(eventId));

        event.cancelEvent(new UserId(hostId));
        eventRepository.save(event);
    }

    public void joinEvent(UUID userId, UUID eventId) {
        Event event =
                eventRepository.findById(new EventId(eventId)).orElseThrow(() -> new EventNotFoundException(eventId));

        User user = userRepository.findById(new UserId(userId)).orElseThrow(() -> new UserNotFoundException(userId));

        Participant participant =
                new Participant(user.getId(), user.getFirstName(), user.getLastName(), user.getAvatarUrl());

        event.addParticipant(participant);

        eventRepository.save(event);
        messagePublisher.publish(
                new EventMessage(event.getId().value(), user.getId().value(), ParticipationStatus.JOINED));
    }

    public void leaveEvent(UUID userId, UUID eventId) {
        Event event =
                eventRepository.findById(new EventId(eventId)).orElseThrow(() -> new EventNotFoundException(eventId));

        Participant participant = event.getParticipants().stream()
                .filter(p -> p.id().equals(new UserId(userId)))
                .findFirst()
                .orElseThrow(() -> new UserNotFoundException(userId));

        event.removeParticipant(participant);

        eventRepository.save(event);
        messagePublisher.publish(new EventMessage(event.getId().value(), userId, ParticipationStatus.LEFT));
    }
}
