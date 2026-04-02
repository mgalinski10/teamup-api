package com.teamup.backend.infrastructure.persistence.adapter;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.teamup.backend.domain.model.event.Event;
import com.teamup.backend.domain.model.event.EventId;
import com.teamup.backend.domain.repository.EventRepository;
import com.teamup.backend.infrastructure.persistence.mapper.EventMapper;
import com.teamup.backend.infrastructure.persistence.repository.EventJpaRepository;

@Repository
public class EventRepositoryAdapter implements EventRepository {

    private final EventJpaRepository eventJpaRepository;
    private final EventMapper eventMapper;

    public EventRepositoryAdapter(EventJpaRepository eventJpaRepository, EventMapper eventMapper) {
        this.eventJpaRepository = eventJpaRepository;
        this.eventMapper = eventMapper;
    }

    @Override
    public void save(Event event) {
        eventJpaRepository.save(eventMapper.toEntity(event));
    }

    @Override
    public Optional<Event> findById(EventId eventId) {
        return eventJpaRepository.findById(eventId.value()).map(eventMapper::toDomain);
    }

    @Override
    public List<Event> findAll() {
        return eventJpaRepository.findAll().stream().map(eventMapper::toDomain).toList();
    }

    @Override
    public void delete(EventId eventId) {
        eventJpaRepository.deleteById(eventId.value());
    }
}
