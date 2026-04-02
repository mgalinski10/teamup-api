package com.teamup.backend.infrastructure.persistence.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.teamup.backend.infrastructure.persistence.entity.EventJpaEntity;

public interface EventJpaRepository extends JpaRepository<EventJpaEntity, UUID> {}
