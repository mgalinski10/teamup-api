package com.teamup.backend.application.avatar;

import java.util.UUID;

public interface AvatarStorage {
    String store(UUID userId, byte[] data, String contentType);

    AvatarData load(UUID userId);
}
