package com.teamup.backend.domain.repository;

import java.util.List;
import java.util.Optional;

import com.teamup.backend.domain.model.event.Event;
import com.teamup.backend.domain.model.event.EventId;

public interface EventRepository {
    void save(Event event);

    Optional<Event> findById(EventId eventId);

    List<Event> findAll();

    void delete(EventId eventId);
}
