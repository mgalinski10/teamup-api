package com.teamup.backend.application.user.exception;

import java.util.UUID;

public class AvatarNotFoundException extends RuntimeException {
    public AvatarNotFoundException(UUID userId) {
        super("Avatar not found for user: " + userId);
    }
}
