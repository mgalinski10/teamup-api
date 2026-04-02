package com.teamup.backend.application.user.dto;

import java.util.UUID;

import com.teamup.backend.application.address.AddressDto;

public record UserDto(
        UUID id,
        String email,
        String firstName,
        String lastName,
        String gender,
        String bio,
        String avatarUrl,
        String role,
        AddressDto address) {}
