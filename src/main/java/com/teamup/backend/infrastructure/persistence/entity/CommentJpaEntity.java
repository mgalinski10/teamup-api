package com.teamup.backend.infrastructure.persistence.entity;

import java.util.UUID;

import jakarta.persistence.*;
import lombok.*;

@Entity(name = "comments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CommentJpaEntity {
    @Id
    private UUID id;

    private String content;

    private UUID authorId;

    @ManyToOne
    @JoinColumn(name = "event_id")
    private EventJpaEntity event;
}
