package com.teamup.backend.application.facility.mapper;

import com.teamup.backend.application.facility.dto.FacilityDto;
import com.teamup.backend.domain.model.facility.Facility;
import com.teamup.backend.domain.model.sport.Sport;

public class FacilityMapper {
    public FacilityMapper() {}
    ;

    public static FacilityDto toDto(Facility facility) {
        return new FacilityDto(
                facility.getId().value(),
                facility.getName(),
                facility.getAddress().streetName(),
                facility.getAddress().streetNumber(),
                facility.getAddress().postCode().value(),
                facility.getAddress().city(),
                facility.getAvailableSports().stream().map(Sport::toString).toList());
    }

    public static Facility toDomain(FacilityDto dto) {
        throw new UnsupportedOperationException("NYI");
    }
}
