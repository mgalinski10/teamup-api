package com.teamup.backend.application.facility.dto;

import java.util.List;
import java.util.UUID;

public record FacilityDto(
        UUID id, String name, String streetName, int streetNumber, String postCode, String city, List<String> sports) {}
