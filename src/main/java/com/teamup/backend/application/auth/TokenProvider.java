package com.teamup.backend.application.auth;

import java.util.UUID;

public interface TokenProvider {
    String generateToken(UUID userId, String role);
}
