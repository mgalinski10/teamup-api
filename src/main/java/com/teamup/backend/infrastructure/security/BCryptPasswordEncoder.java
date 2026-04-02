package com.teamup.backend.infrastructure.security;

import org.springframework.stereotype.Component;

import com.teamup.backend.application.auth.PasswordEncoder;

@Component
public class BCryptPasswordEncoder implements PasswordEncoder {
    private final org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder encoder;

    public BCryptPasswordEncoder(org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder encoder) {
        this.encoder = encoder;
    }

    @Override
    public String encode(String value) {
        return encoder.encode(value);
    }

    @Override
    public boolean matches(String raw, String encoded) {
        return encoder.matches(raw, encoded);
    }
}
