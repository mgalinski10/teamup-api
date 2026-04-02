package com.teamup.backend.infrastructure.persistence.mapper;

import org.springframework.stereotype.Component;

import com.teamup.backend.domain.model.comment.Comment;
import com.teamup.backend.domain.model.comment.CommentContent;
import com.teamup.backend.domain.model.comment.CommentId;
import com.teamup.backend.domain.model.event.EventId;
import com.teamup.backend.domain.model.user.UserId;
import com.teamup.backend.infrastructure.persistence.entity.CommentJpaEntity;
import com.teamup.backend.infrastructure.persistence.entity.EventJpaEntity;

@Component
public class CommentMapper {

    public CommentJpaEntity toEntity(Comment comment) {
        EventJpaEntity eventRef =
                EventJpaEntity.builder().id(comment.getEventId().value()).build();

        return CommentJpaEntity.builder()
                .id(comment.getId().value())
                .content(comment.getContent().value())
                .authorId(comment.getAuthorId().value())
                .event(eventRef)
                .build();
    }

    public Comment toDomain(CommentJpaEntity entity) {
        return new Comment(
                new CommentId(entity.getId()),
                new CommentContent(entity.getContent()),
                new UserId(entity.getAuthorId()),
                new EventId(entity.getEvent().getId()));
    }
}
