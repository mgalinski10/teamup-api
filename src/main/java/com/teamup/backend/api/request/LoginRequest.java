package com.teamup.backend.api.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Builder;

@Builder
public record LoginRequest(
        @NotBlank @Email @Schema(example = "jan@teamup.com") String email,

        @NotBlank @Size(min = 6) @Schema(example = "kowalski1")
        String password) {}
