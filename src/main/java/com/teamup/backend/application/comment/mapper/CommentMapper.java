package com.teamup.backend.application.comment.mapper;

import com.teamup.backend.application.comment.dto.CommentDto;
import com.teamup.backend.domain.model.comment.Comment;

public class CommentMapper {
    public CommentMapper() {}
    ;

    public static CommentDto toDto(Comment comment) {
        return new CommentDto(
                comment.getId().value(),
                comment.getContent().value(),
                comment.getAuthorId().value(),
                comment.getEventId().value());
    }

    public static Comment toDomain(CommentDto dto) {
        throw new UnsupportedOperationException("NYI");
    }
}
