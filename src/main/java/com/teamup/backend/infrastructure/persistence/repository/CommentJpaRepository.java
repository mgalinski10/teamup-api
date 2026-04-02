package com.teamup.backend.infrastructure.persistence.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.teamup.backend.infrastructure.persistence.entity.CommentJpaEntity;

public interface CommentJpaRepository extends JpaRepository<CommentJpaEntity, UUID> {
    List<CommentJpaEntity> findByEvent_Id(UUID eventId);
}
