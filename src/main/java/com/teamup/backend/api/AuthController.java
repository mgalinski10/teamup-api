package com.teamup.backend.api;

import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.teamup.backend.api.request.LoginRequest;
import com.teamup.backend.api.request.RegisterRequest;
import com.teamup.backend.application.auth.AuthService;
import com.teamup.backend.application.auth.dto.LoginUserDto;
import com.teamup.backend.application.auth.dto.RegisterUserDto;
import com.teamup.backend.application.user.dto.UserDto;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserDto> register(@Valid @RequestBody RegisterRequest request) {
        var response = authService.registerUser(
                new RegisterUserDto(request.firstName(), request.lastName(), request.email(), request.password()));

        URI location = URI.create("");

        return ResponseEntity.created(location).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@Valid @RequestBody LoginRequest request) {
        var token = authService.loginUser(new LoginUserDto(request.email(), request.password()));

        return ResponseEntity.ok(token);
    }
}
