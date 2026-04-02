package com.teamup.backend.infrastructure.persistence.adapter;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.teamup.backend.domain.model.comment.Comment;
import com.teamup.backend.domain.model.comment.CommentId;
import com.teamup.backend.domain.model.event.EventId;
import com.teamup.backend.domain.repository.CommentRepository;
import com.teamup.backend.infrastructure.persistence.mapper.CommentMapper;
import com.teamup.backend.infrastructure.persistence.repository.CommentJpaRepository;

@Repository
public class CommentRepositoryAdapter implements CommentRepository {
    private final CommentJpaRepository commentJpaRepository;
    private final CommentMapper commentMapper;

    public CommentRepositoryAdapter(CommentJpaRepository commentJpaRepository, CommentMapper commentMapper) {
        this.commentJpaRepository = commentJpaRepository;
        this.commentMapper = commentMapper;
    }

    @Override
    public void save(Comment comment) {
        commentJpaRepository.save(commentMapper.toEntity(comment));
    }

    @Override
    public List<Comment> findByEventId(EventId eventId) {
        return commentJpaRepository.findByEvent_Id(eventId.value()).stream()
                .map(commentMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Comment> findById(CommentId commentId) {
        return commentJpaRepository.findById(commentId.value()).map(commentMapper::toDomain);
    }

    @Override
    public void delete(CommentId commentId) {
        commentJpaRepository.deleteById(commentId.value());
    }
}
