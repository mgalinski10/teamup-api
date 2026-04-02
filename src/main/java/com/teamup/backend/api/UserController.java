package com.teamup.backend.api;

import java.io.IOException;
import java.util.UUID;

import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.teamup.backend.api.request.UpdateUserAddress;
import com.teamup.backend.api.request.UpdateUserRequest;
import com.teamup.backend.application.avatar.AvatarData;
import com.teamup.backend.application.event.dto.EventDto;
import com.teamup.backend.application.user.UserService;
import com.teamup.backend.application.user.dto.UpdateUserAddressDto;
import com.teamup.backend.application.user.dto.UpdateUserDetailsDto;
import com.teamup.backend.application.user.dto.UserDto;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{userId}")
    public ResponseEntity<UserDto> getUserById(@PathVariable UUID userId) {
        UserDto response = userService.getById(userId);

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{userId}/profile")
    public ResponseEntity<UserDto> updateUserDetails(
            @PathVariable UUID userId, @RequestBody UpdateUserRequest request) {
        UserDto response = userService.updateUserDetails(
                userId, new UpdateUserDetailsDto(request.firstName(), request.lastName(), request.bio()));

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{userId}/address")
    public ResponseEntity<UserDto> updateUserAddress(
            @PathVariable UUID userId, @RequestBody UpdateUserAddress request) {
        UserDto response = userService.updateUserAddress(
                userId,
                new UpdateUserAddressDto(
                        request.streetName(), request.streetNumber(), request.postCode(), request.city()));

        return ResponseEntity.ok(response);
    }

    @PostMapping(value = "/{userId}/avatar", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<UserDto> updateUserAvatar(
            @PathVariable UUID userId, @RequestParam("file") MultipartFile file) {
        try {
            UserDto response = userService.updateAvatar(userId, file.getBytes(), file.getContentType());
            return ResponseEntity.ok(response);
        } catch (IOException e) {
            throw new RuntimeException("Could not process uploaded file", e);
        }
    }

    @GetMapping("/{userId}/avatar")
    public ResponseEntity<byte[]> getAvatar(@PathVariable UUID userId) {
        AvatarData avatar = userService.loadAvatar(userId);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_TYPE, avatar.contentType())
                .body(avatar.data());
    }

    @GetMapping("/{userId}/events")
    public ResponseEntity<Page<EventDto>> getUserEvents(
            @PathVariable UUID userId,
            @ParameterObject @PageableDefault(sort = "name", direction = Sort.Direction.ASC) Pageable pageable,
            @RequestParam(required = false) String name,
            @RequestParam(defaultValue = "false") boolean isAuthor) {
        Page<EventDto> response = userService.getAllEventsWithUser(userId, pageable, name, isAuthor);

        return ResponseEntity.ok(response);
    }
}
