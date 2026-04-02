package com.teamup.backend.application.messaging;

import java.util.UUID;

public interface DomainMessage {
    UUID getChannelId();
}
