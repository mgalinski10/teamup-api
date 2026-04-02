package com.teamup.backend.application.comment;

import java.util.List;
import java.util.UUID;

import com.teamup.backend.application.comment.dto.CommentDto;
import com.teamup.backend.application.comment.dto.CommentMessage;
import com.teamup.backend.application.comment.dto.CommentMessageType;
import com.teamup.backend.application.comment.exception.CommentNotFoundException;
import com.teamup.backend.application.comment.mapper.CommentMapper;
import com.teamup.backend.application.event.exception.EventNotFoundException;
import com.teamup.backend.application.messaging.MessagePublisher;
import com.teamup.backend.domain.model.comment.Comment;
import com.teamup.backend.domain.model.comment.CommentContent;
import com.teamup.backend.domain.model.comment.CommentId;
import com.teamup.backend.domain.model.event.EventId;
import com.teamup.backend.domain.model.user.UserId;
import com.teamup.backend.domain.repository.CommentRepository;
import com.teamup.backend.domain.repository.EventRepository;

public class CommentService {
    private final CommentRepository commentRepository;
    private final EventRepository eventRepository;
    private final MessagePublisher messagePublisher;

    public CommentService(
            CommentRepository commentRepository, EventRepository eventRepository, MessagePublisher messagePublisher) {
        this.commentRepository = commentRepository;
        this.eventRepository = eventRepository;
        this.messagePublisher = messagePublisher;
    }

    public CommentDto createComment(UUID eventId, UUID authorId, String content) {
        eventRepository.findById(new EventId(eventId)).orElseThrow(() -> new EventNotFoundException(eventId));

        Comment comment = new Comment(
                new CommentId(UUID.randomUUID()),
                new CommentContent(content),
                new UserId(authorId),
                new EventId(eventId));

        commentRepository.save(comment);

        messagePublisher.publish(
                new CommentMessage(comment.getId().value(), comment.getEventId().value(), CommentMessageType.CREATED));
        return CommentMapper.toDto(comment);
    }

    public List<CommentDto> getAllComments(UUID eventId) {
        return commentRepository.findByEventId(new EventId(eventId)).stream()
                .map(CommentMapper::toDto)
                .toList();
    }

    public CommentDto updateComment(UUID commentId, UUID authorId, String content) {
        Comment comment = commentRepository
                .findById(new CommentId(commentId))
                .orElseThrow(() -> new CommentNotFoundException(commentId));

        comment.updateContent(new CommentContent(content), new UserId(authorId));

        commentRepository.save(comment);

        messagePublisher.publish(
                new CommentMessage(comment.getId().value(), comment.getEventId().value(), CommentMessageType.UPDATED));
        return CommentMapper.toDto(comment);
    }

    public void deleteComment(UUID commentId, UUID authorId) {
        Comment comment = commentRepository
                .findById(new CommentId(commentId))
                .orElseThrow(() -> new CommentNotFoundException(commentId));

        if (!comment.getAuthorId().equals(new UserId(authorId))) {
            throw new IllegalArgumentException("Only author can delete a comment.");
        }

        commentRepository.delete(new CommentId(commentId));
        messagePublisher.publish(
                new CommentMessage(comment.getId().value(), comment.getEventId().value(), CommentMessageType.DELETED));
    }
}
