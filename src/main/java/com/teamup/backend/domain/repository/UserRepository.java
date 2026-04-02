package com.teamup.backend.domain.repository;

import java.util.Optional;

import com.teamup.backend.domain.model.user.Email;
import com.teamup.backend.domain.model.user.User;
import com.teamup.backend.domain.model.user.UserId;

public interface UserRepository {
    void save(User user);

    Optional<User> findByEmail(Email email);

    Optional<User> findById(UserId userId);

    void delete(UserId userId);
}
