package com.teamup.backend.infrastructure.storage;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.teamup.backend.application.avatar.AvatarData;
import com.teamup.backend.application.avatar.AvatarStorage;
import com.teamup.backend.application.user.exception.AvatarNotFoundException;

@Component
public class LocalAvatarStorage implements AvatarStorage {

    private static final Map<String, String> CONTENT_TYPE_TO_EXT =
            Map.of("image/png", "png", "image/gif", "gif", "image/jpeg", "jpg", "image/jpg", "jpg");

    private static final Map<String, String> EXT_TO_CONTENT_TYPE =
            Map.of("png", "image/png", "gif", "image/gif", "jpg", "image/jpeg");

    private static final Set<String> KNOWN_EXTENSIONS = Set.of("png", "gif", "jpg");

    private final Path uploadDir;

    public LocalAvatarStorage(@Value("${avatar.upload-dir}") String uploadDir) {
        this.uploadDir = Path.of(uploadDir);
        try {
            Files.createDirectories(this.uploadDir);
        } catch (IOException e) {
            throw new RuntimeException("Could not initialize avatar storage directory", e);
        }
    }

    @Override
    public String store(UUID userId, byte[] data, String contentType) {
        String extension = CONTENT_TYPE_TO_EXT.getOrDefault(contentType, "jpg");

        for (String ext : KNOWN_EXTENSIONS) {
            try {
                Files.deleteIfExists(uploadDir.resolve(userId + "." + ext));
            } catch (IOException ignored) {
            }
        }

        Path target = uploadDir.resolve(userId + "." + extension);
        try {
            Files.write(target, data);
        } catch (IOException e) {
            throw new RuntimeException("Could not save avatar for user: " + userId, e);
        }

        return "/api/v1/users/" + userId + "/avatar";
    }

    @Override
    public AvatarData load(UUID userId) {
        for (Map.Entry<String, String> entry : EXT_TO_CONTENT_TYPE.entrySet()) {
            Path path = uploadDir.resolve(userId + "." + entry.getKey());
            if (Files.exists(path)) {
                try {
                    return new AvatarData(Files.readAllBytes(path), entry.getValue());
                } catch (IOException e) {
                    throw new RuntimeException("Could not read avatar for user: " + userId, e);
                }
            }
        }
        throw new AvatarNotFoundException(userId);
    }
}
