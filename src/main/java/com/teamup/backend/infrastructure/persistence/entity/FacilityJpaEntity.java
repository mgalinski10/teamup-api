package com.teamup.backend.infrastructure.persistence.entity;

import java.util.List;
import java.util.UUID;

import jakarta.persistence.*;
import lombok.*;

@Entity(name = "facilities")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FacilityJpaEntity {
    @Id
    private UUID id;

    private String name;

    private double latitude;

    private double longitude;

    private String googleMapsURL;

    @Embedded
    private AddressEmbeddable address;

    @ElementCollection
    @CollectionTable(name = "facility_sport")
    private List<String> sports; // sporty filtry po idku

    @OneToMany(mappedBy = "facility")
    private List<EventJpaEntity> events;
}
