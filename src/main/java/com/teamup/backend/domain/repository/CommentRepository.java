package com.teamup.backend.domain.repository;

import java.util.List;
import java.util.Optional;

import com.teamup.backend.domain.model.comment.Comment;
import com.teamup.backend.domain.model.comment.CommentId;
import com.teamup.backend.domain.model.event.EventId;

public interface CommentRepository {
    void save(Comment comment);

    List<Comment> findByEventId(EventId eventId);

    Optional<Comment> findById(CommentId commentId);

    void delete(CommentId commentId);
}
