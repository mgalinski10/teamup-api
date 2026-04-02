package com.teamup.backend.infrastructure.persistence.entity;

import java.util.UUID;

import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ParticipantEmbeddable {
    private UUID userId;
    private String firstName;
    private String lastName;
    private String avatarUrl;
}
