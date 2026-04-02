package com.teamup.backend.infrastructure.persistence.adapter;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.teamup.backend.domain.model.user.Email;
import com.teamup.backend.domain.model.user.User;
import com.teamup.backend.domain.model.user.UserId;
import com.teamup.backend.domain.repository.UserRepository;
import com.teamup.backend.infrastructure.persistence.mapper.UserMapper;
import com.teamup.backend.infrastructure.persistence.repository.UserJpaRepository;

@Repository
public class UserRepositoryAdapter implements UserRepository {

    private final UserJpaRepository userJpaRepository;
    private final UserMapper userMapper;

    public UserRepositoryAdapter(UserJpaRepository userJpaRepository, UserMapper userMapper) {
        this.userJpaRepository = userJpaRepository;
        this.userMapper = userMapper;
    }

    @Override
    public void save(User user) {
        userJpaRepository.save(userMapper.toEntity(user));
    }

    @Override
    public Optional<User> findByEmail(Email email) {
        return userJpaRepository.findByEmail(email.value()).map(userMapper::toDomain);
    }

    @Override
    public Optional<User> findById(UserId userId) {
        return userJpaRepository.findById(userId.value()).map(userMapper::toDomain);
    }

    @Override
    public void delete(UserId userId) {
        userJpaRepository.deleteById(userId.value());
    }
}
