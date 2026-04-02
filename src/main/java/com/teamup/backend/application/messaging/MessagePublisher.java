package com.teamup.backend.application.messaging;

public interface MessagePublisher {
    void publish(DomainMessage message);
}
