package com.teamup.backend.domain.model.event;

public record PlayersLimit(int value) {
    private static final int MAX_PLAYERS = 50;

    public PlayersLimit {
        if (value <= 0) {
            throw new IllegalArgumentException("Players limit must be greater than 0.");
        }

        if (value > MAX_PLAYERS) {
            throw new IllegalArgumentException("Players limit cannot exceed 50.");
        }
    }
}
