package com.teamup.backend.application.auth;

import java.util.UUID;

import com.teamup.backend.application.auth.dto.LoginUserDto;
import com.teamup.backend.application.auth.dto.RegisterUserDto;
import com.teamup.backend.application.auth.exception.InvalidCredentialsException;
import com.teamup.backend.application.user.dto.UserDto;
import com.teamup.backend.application.user.exception.UserAlreadyExistsException;
import com.teamup.backend.application.user.mapper.UserMapper;
import com.teamup.backend.domain.model.address.Address;
import com.teamup.backend.domain.model.address.PostCode;
import com.teamup.backend.domain.model.common.FirstName;
import com.teamup.backend.domain.model.common.LastName;
import com.teamup.backend.domain.model.user.*;
import com.teamup.backend.domain.repository.UserRepository;

public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenProvider tokenProvider;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, TokenProvider tokenProvider) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.tokenProvider = tokenProvider;
    }

    public UserDto registerUser(RegisterUserDto dto) {
        userRepository.findByEmail(new Email(dto.email())).ifPresent(u -> {
            throw new UserAlreadyExistsException(dto.email());
        });

        User user = new User(
                new UserId(UUID.randomUUID()),
                new Email(dto.email()),
                passwordEncoder.encode(dto.password()),
                new FirstName(dto.firstName()),
                new LastName(dto.lastName()),
                Gender.UNDISCLOSED,
                new Bio(""),
                new Address("Wrzosowa", 28, new PostCode("84-208"), "Warzenko"),
                "",
                UserRole.USER);

        userRepository.save(user);

        return UserMapper.toDto(user);
    }

    public String loginUser(LoginUserDto dto) {
        User user = userRepository.findByEmail(new Email(dto.email())).orElseThrow(InvalidCredentialsException::new);

        if (!passwordEncoder.matches(dto.password(), user.getPassword())) {
            throw new InvalidCredentialsException();
        }

        return tokenProvider.generateToken(user.getId().value(), user.getRole().toString());
    }
}
