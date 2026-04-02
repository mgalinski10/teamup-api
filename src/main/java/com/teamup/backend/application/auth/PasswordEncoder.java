package com.teamup.backend.application.auth;

public interface PasswordEncoder {
    String encode(String value);

    boolean matches(String raw, String encoded);
}
