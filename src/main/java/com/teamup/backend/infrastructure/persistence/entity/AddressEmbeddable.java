package com.teamup.backend.infrastructure.persistence.entity;

import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AddressEmbeddable {
    private String streetName;
    private int streetNumber;
    private String postCode;
    private String city;
}
