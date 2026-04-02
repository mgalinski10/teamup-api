package com.teamup.backend.api;

import java.net.URI;
import java.util.UUID;

import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import com.teamup.backend.api.request.CreateEventRequest;
import com.teamup.backend.api.request.UpdateEventRequest;
import com.teamup.backend.application.event.EventService;
import com.teamup.backend.application.event.dto.CreateEventDto;
import com.teamup.backend.application.event.dto.EventDto;
import com.teamup.backend.application.event.dto.UpdateEventDto;

@RestController
@RequestMapping("/api/v1/events")
public class EventController {
    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @PostMapping
    public ResponseEntity<EventDto> createEvent(
            @AuthenticationPrincipal UUID userId, @RequestBody CreateEventRequest request) {
        EventDto response = eventService.createEvent(
                userId,
                new CreateEventDto(
                        request.title(),
                        request.description(),
                        request.sport(),
                        request.startTime(),
                        request.endTime(),
                        request.facilityId(),
                        request.playersLimit()));

        URI location = URI.create("");

        return ResponseEntity.created(location).body(response);
    }

    @GetMapping("/{eventId}")
    public ResponseEntity<EventDto> getEventById(@PathVariable UUID eventId) {
        EventDto response = eventService.getById(eventId);

        return ResponseEntity.ok().body(response);
    }

    @GetMapping
    public ResponseEntity<Page<EventDto>> getAllEvents(
            @ParameterObject @PageableDefault(sort = "startTime", direction = Sort.Direction.ASC) Pageable pageable,
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String sport,
            @RequestParam(required = false) String status) {
        Page<EventDto> response = eventService.getAllEvents(pageable, title, sport, status);

        return ResponseEntity.ok().body(response);
    }

    @PatchMapping("/{eventId}")
    public ResponseEntity<EventDto> updateEvent(
            @AuthenticationPrincipal UUID userId, @PathVariable UUID eventId, @RequestBody UpdateEventRequest request) {
        EventDto response = eventService.updateEvent(
                userId,
                eventId,
                new UpdateEventDto(
                        request.title(),
                        request.description(),
                        request.startDateTime(),
                        request.endDateTime(),
                        request.playersLimit()));

        return ResponseEntity.ok().body(response);
    }

    @PatchMapping("/{eventId}/join")
    public ResponseEntity<Void> joinEvent(@AuthenticationPrincipal UUID userId, @PathVariable UUID eventId) {
        eventService.joinEvent(userId, eventId);

        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{eventId}/leave")
    public ResponseEntity<Void> leaveEvent(@AuthenticationPrincipal UUID userId, @PathVariable UUID eventId) {
        eventService.leaveEvent(userId, eventId);

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{eventId}/cancel")
    public ResponseEntity<Void> cancelEvent(@AuthenticationPrincipal UUID userId, @PathVariable UUID eventId) {
        eventService.deleteEvent(userId, eventId);

        return ResponseEntity.noContent().build();
    }
}
