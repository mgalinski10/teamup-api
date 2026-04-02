package com.teamup.backend.api.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UpdateUserAddress(
        @NotBlank String streetName,
        @NotNull int streetNumber,
        @NotBlank String postCode,
        @NotBlank String city) {}
