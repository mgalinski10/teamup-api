package com.teamup.backend.application.facility.exception;

import java.util.UUID;

public class FacilityNotFoundException extends RuntimeException {
    public FacilityNotFoundException(UUID facilityId) {
        super("FacilityJpaEntity not found: " + facilityId);
    }
}
