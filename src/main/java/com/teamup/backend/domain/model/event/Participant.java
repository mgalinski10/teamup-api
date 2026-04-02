package com.teamup.backend.domain.model.event;

import com.teamup.backend.domain.model.common.FirstName;
import com.teamup.backend.domain.model.common.LastName;
import com.teamup.backend.domain.model.user.UserId;

public record Participant(UserId id, FirstName firstName, LastName lastName, String avatarUrl) {}
