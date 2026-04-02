package com.teamup.backend.infrastructure.persistence.mapper;

import org.springframework.stereotype.Component;

import com.teamup.backend.domain.model.address.Address;
import com.teamup.backend.domain.model.address.PostCode;
import com.teamup.backend.domain.model.common.FirstName;
import com.teamup.backend.domain.model.common.LastName;
import com.teamup.backend.domain.model.user.*;
import com.teamup.backend.infrastructure.persistence.entity.AddressEmbeddable;
import com.teamup.backend.infrastructure.persistence.entity.UserJpaEntity;

@Component
public class UserMapper {

    public UserJpaEntity toEntity(User user) {
        AddressEmbeddable address = AddressEmbeddable.builder()
                .city(user.getAddress().city())
                .streetName(user.getAddress().streetName())
                .postCode(user.getAddress().postCode().value())
                .streetNumber(user.getAddress().streetNumber())
                .build();

        return UserJpaEntity.builder()
                .id(user.getId().value())
                .email(user.getEmail().value())
                .password(user.getPassword())
                .firstName(user.getFirstName().value())
                .lastName(user.getLastName().value())
                .gender(user.getGender().toString())
                .bio(user.getBio().value())
                .address(address)
                .avatarUrl(user.getAvatarUrl())
                .role(user.getRole().toString())
                .build();
    }

    public User toDomain(UserJpaEntity entity) {
        return new User(
                new UserId(entity.getId()),
                new Email(entity.getEmail()),
                entity.getPassword(),
                new FirstName(entity.getFirstName()),
                new LastName(entity.getLastName()),
                Gender.valueOf(entity.getGender()),
                new Bio(entity.getBio()),
                new Address(
                        entity.getAddress().getStreetName(),
                        entity.getAddress().getStreetNumber(),
                        new PostCode(entity.getAddress().getPostCode()),
                        entity.getAddress().getCity()),
                entity.getAvatarUrl(),
                UserRole.valueOf(entity.getRole()));
    }
}
