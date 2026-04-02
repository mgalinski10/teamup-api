package com.teamup.backend.infrastructure.persistence.entity;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.*;
import lombok.*;

@Entity(name = "events")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EventJpaEntity {
    @Id
    private UUID id;

    private String title;

    private String description;

    private String sport;

    private OffsetDateTime startTime;

    private OffsetDateTime endTime;

    private String status;

    private int playersLimit;

    private UUID hostId;

    @ElementCollection
    @CollectionTable(name = "event_participants", joinColumns = @JoinColumn(name = "event_id"))
    private List<ParticipantEmbeddable> participants = new ArrayList<>();

    @OneToMany(mappedBy = "event", cascade = CascadeType.ALL)
    private List<CommentJpaEntity> commentJpaEntities = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "facility_id")
    private FacilityJpaEntity facility;
}
