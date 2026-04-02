package com.teamup.backend.domain.model.event;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.teamup.backend.domain.model.facility.FacilityId;
import com.teamup.backend.domain.model.sport.Sport;
import com.teamup.backend.domain.model.user.UserId;

public class Event {
    private EventId id;
    private EventTitle title;
    private EventDescription description;
    private Sport sport;
    private EventDataRange eventDataRange;
    private EventStatus status;
    private PlayersLimit playersLimit;
    private FacilityId facilityId;
    private Participant host;
    private List<Participant> participants;

    public Event(
            EventId id,
            EventTitle title,
            EventDescription description,
            Sport sport,
            EventDataRange eventDataRange,
            PlayersLimit playersLimit,
            FacilityId facilityId,
            Participant host) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.sport = sport;
        this.eventDataRange = eventDataRange;
        this.status = EventStatus.PLANNED;
        this.playersLimit = playersLimit;
        this.facilityId = facilityId;
        this.host = host;
        this.participants = new ArrayList<>();

        this.participants.add(host);
    }

    public Event(
            EventId id,
            EventTitle title,
            EventDescription description,
            Sport sport,
            EventDataRange eventDataRange,
            EventStatus status,
            PlayersLimit playersLimit,
            FacilityId facilityId,
            Participant host,
            List<Participant> participants) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.sport = sport;
        this.eventDataRange = eventDataRange;
        this.status = status;
        this.playersLimit = playersLimit;
        this.facilityId = facilityId;
        this.host = host;
        this.participants = new ArrayList<>(participants);
    }

    public void updateDataRange(UserId requestingUserId, EventDataRange newEventDataRange) {
        validateIsHost(requestingUserId);

        if (status != EventStatus.PLANNED) {
            throw new IllegalStateException("Cannot modify event that is not planned.");
        }

        this.eventDataRange = newEventDataRange;
    }

    public void changeHost(UserId requestingUserId, Participant newHost) {
        validateIsHost(requestingUserId);

        if (status != EventStatus.PLANNED) {
            throw new IllegalStateException("Cannot change host when event is not planned.");
        }

        if (!participants.contains(newHost)) {
            throw new IllegalArgumentException("Host must be a participant.");
        }

        this.host = newHost;
    }

    public void updatePlayersLimit(UserId requestingUserId, PlayersLimit newPlayersLimit) {
        validateIsHost(requestingUserId);

        if (newPlayersLimit.value() <= participants.size()) {
            throw new IllegalArgumentException("Players limit cannot be lower than current participants number.");
        }

        this.playersLimit = newPlayersLimit;
    }

    public void updateEventTitle(UserId requestingUserId, EventTitle newTitle) {
        validateIsHost(requestingUserId);

        this.title = newTitle;
    }

    public void updateEventDescription(UserId requestingUserId, EventDescription newDescription) {
        validateIsHost(requestingUserId);

        this.description = newDescription;
    }

    public void cancelEvent(UserId requestingUserId) {
        validateIsHost(requestingUserId);

        if (status != EventStatus.PLANNED) {
            throw new IllegalStateException(
                    "Cannot cancel event that is not in PLANNED status. Current status: " + status);
        }

        this.status = EventStatus.CANCELLED;
    }

    public void addParticipant(Participant newParticipant) {
        if (status != EventStatus.PLANNED) {
            throw new IllegalStateException("Cannot join event that is not planned.");
        }

        if (participants.contains(newParticipant)) {
            throw new IllegalArgumentException("User is already a participant.");
        }

        if (participants.size() == playersLimit.value()) {
            throw new IllegalArgumentException("Event is full.");
        }

        participants.add(newParticipant);
    }

    public void removeParticipant(Participant participant) {
        if (status != EventStatus.PLANNED) {
            throw new IllegalStateException("Cannot leave event that is not planned.");
        }

        if (host.equals(participant)) {
            throw new IllegalArgumentException("Host cannot leave the event.");
        }

        if (!participants.contains(participant)) {
            throw new IllegalArgumentException("User not found.");
        }

        participants.remove(participant);
    }

    private void validateIsHost(UserId requestingUserId) {
        if (!host.id().equals(requestingUserId)) {
            throw new IllegalArgumentException("Only host can edit the event.");
        }
    }

    public EventId getId() {
        return id;
    }

    public EventTitle getTitle() {
        return title;
    }

    public EventDescription getDescription() {
        return description;
    }

    public Sport getSport() {
        return sport;
    }

    public EventDataRange getEventDataRange() {
        return eventDataRange;
    }

    public EventStatus getStatus() {
        return status;
    }

    public PlayersLimit getPlayersLimit() {
        return playersLimit;
    }

    public FacilityId getFacilityId() {
        return facilityId;
    }

    public UserId getHostId() {
        return host.id();
    }

    public List<Participant> getParticipants() {
        return Collections.unmodifiableList(participants);
    }
}
