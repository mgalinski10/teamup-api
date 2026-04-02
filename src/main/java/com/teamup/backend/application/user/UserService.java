package com.teamup.backend.application.user;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.support.PageableExecutionUtils;

import com.teamup.backend.application.avatar.AvatarData;
import com.teamup.backend.application.avatar.AvatarStorage;
import com.teamup.backend.application.event.dto.EventDto;
import com.teamup.backend.application.event.mapper.EventMapper;
import com.teamup.backend.application.user.dto.UpdateUserAddressDto;
import com.teamup.backend.application.user.dto.UpdateUserDetailsDto;
import com.teamup.backend.application.user.dto.UserDto;
import com.teamup.backend.application.user.exception.UserNotFoundException;
import com.teamup.backend.application.user.mapper.UserMapper;
import com.teamup.backend.domain.model.address.Address;
import com.teamup.backend.domain.model.address.PostCode;
import com.teamup.backend.domain.model.common.FirstName;
import com.teamup.backend.domain.model.common.LastName;
import com.teamup.backend.domain.model.user.Bio;
import com.teamup.backend.domain.model.user.User;
import com.teamup.backend.domain.model.user.UserId;
import com.teamup.backend.domain.repository.EventRepository;
import com.teamup.backend.domain.repository.UserRepository;

public class UserService {
    private final UserRepository userRepository;
    private final EventRepository eventRepository;
    private final AvatarStorage avatarStorage;

    public UserService(UserRepository userRepository, EventRepository eventRepository, AvatarStorage avatarStorage) {
        this.userRepository = userRepository;
        this.eventRepository = eventRepository;
        this.avatarStorage = avatarStorage;
    }

    public UserDto getById(UUID userId) {
        User user = userRepository.findById(new UserId(userId)).orElseThrow(() -> new UserNotFoundException(userId));

        return UserMapper.toDto(user);
    }

    public List<UserDto> getAllUsers() {
        throw new UnsupportedOperationException("NYI");
    }

    /**
     * For MVP implemented in-memory filter. Can be slow with large sets of data.
     * Also, it breaks one of the DDD rule, because class is using Page<T> from springframework module.
     */
    public Page<EventDto> getAllEventsWithUser(UUID userId, Pageable pageable, String name, Boolean isAuthor) {
        List<EventDto> filtered = eventRepository.findAll().stream()
                .filter(e -> isAuthor
                        ? e.getHostId().value().equals(userId)
                        : e.getParticipants().stream()
                                        .anyMatch(p -> p.id().value().equals(userId))
                                && !e.getHostId().value().equals(userId))
                .filter(e -> name == null || e.getTitle().value().contains(name))
                .map(EventMapper::toDto)
                .toList();

        return PageableExecutionUtils.getPage(filtered, pageable, filtered::size);
    }

    public UserDto updateUserDetails(UUID userId, UpdateUserDetailsDto dto) {
        User user = userRepository.findById(new UserId(userId)).orElseThrow(() -> new UserNotFoundException(userId));

        if (dto.firstName() != null || dto.lastName() != null || dto.bio() != null) {
            user.changeProfileDetails(
                    dto.firstName() != null ? new FirstName(dto.firstName()) : user.getFirstName(),
                    dto.lastName() != null ? new LastName(dto.lastName()) : user.getLastName(),
                    dto.bio() != null ? new Bio(dto.bio()) : user.getBio());
        }

        userRepository.save(user);
        return UserMapper.toDto(user);
    }

    public UserDto updateUserAddress(UUID userId, UpdateUserAddressDto dto) {
        User user = userRepository.findById(new UserId(userId)).orElseThrow(() -> new UserNotFoundException(userId));

        user.changeAddress(new Address(dto.streetName(), dto.streetNumber(), new PostCode(dto.postCode()), dto.city()));

        userRepository.save(user);
        return UserMapper.toDto(user);
    }

    public UserDto updateAvatar(UUID userId, byte[] data, String contentType) {
        User user = userRepository.findById(new UserId(userId)).orElseThrow(() -> new UserNotFoundException(userId));

        String avatarUrl = avatarStorage.store(userId, data, contentType);
        user.changeAvatar(avatarUrl);

        userRepository.save(user);
        return UserMapper.toDto(user);
    }

    public AvatarData loadAvatar(UUID userId) {
        userRepository.findById(new UserId(userId)).orElseThrow(() -> new UserNotFoundException(userId));

        return avatarStorage.load(userId);
    }

    public void deleteUser(UUID userId) {
        userRepository.findById(new UserId(userId)).orElseThrow(() -> new UserNotFoundException(userId));

        userRepository.delete(new UserId(userId));
    }
}
