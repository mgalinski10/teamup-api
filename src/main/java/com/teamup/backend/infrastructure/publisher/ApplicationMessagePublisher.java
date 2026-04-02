package com.teamup.backend.infrastructure.publisher;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

import com.teamup.backend.application.messaging.DomainMessage;
import com.teamup.backend.application.messaging.MessagePublisher;

@Component
public class ApplicationMessagePublisher implements MessagePublisher {
    private final SimpMessagingTemplate messagingTemplate;

    public ApplicationMessagePublisher(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @Override
    public void publish(DomainMessage message) {
        messagingTemplate.convertAndSend("/topic/events/" + message.getChannelId(), message);
    }
}
