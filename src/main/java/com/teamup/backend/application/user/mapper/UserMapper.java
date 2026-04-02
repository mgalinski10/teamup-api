package com.teamup.backend.application.user.mapper;

import com.teamup.backend.application.address.AddressMapper;
import com.teamup.backend.application.user.dto.UserDto;
import com.teamup.backend.domain.model.user.*;

public class UserMapper {
    public UserMapper() {}
    ;

    public static UserDto toDto(User user) {
        return new UserDto(
                user.getId().value(),
                user.getEmail().value(),
                user.getFirstName().value(),
                user.getLastName().value(),
                user.getGender().toString(),
                user.getBio().value(),
                user.getAvatarUrl(),
                user.getRole().toString(),
                AddressMapper.toDto(user.getAddress()));
    }

    public static User toDomain(UserDto dto) {
        throw new UnsupportedOperationException("NYI");
    }
}
