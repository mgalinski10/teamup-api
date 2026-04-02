package com.teamup.backend.infrastructure.persistence.entity;

import java.util.UUID;

import jakarta.persistence.*;
import lombok.*;

@Entity(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserJpaEntity {
    @Id
    private UUID id;

    private String email;

    private String password;

    private String firstName;

    private String lastName;

    private String gender;

    private String bio;

    @Embedded
    private AddressEmbeddable address;

    private String avatarUrl;

    private String role;
}
