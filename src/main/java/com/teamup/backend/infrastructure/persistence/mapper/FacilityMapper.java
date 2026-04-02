package com.teamup.backend.infrastructure.persistence.mapper;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.teamup.backend.domain.model.address.Address;
import com.teamup.backend.domain.model.address.PostCode;
import com.teamup.backend.domain.model.facility.Coordinates;
import com.teamup.backend.domain.model.facility.Facility;
import com.teamup.backend.domain.model.facility.FacilityId;
import com.teamup.backend.domain.model.sport.Sport;
import com.teamup.backend.infrastructure.persistence.entity.AddressEmbeddable;
import com.teamup.backend.infrastructure.persistence.entity.FacilityJpaEntity;

@Component
public class FacilityMapper {

    public FacilityJpaEntity toEntity(Facility facility) {
        AddressEmbeddable address = AddressEmbeddable.builder()
                .city(facility.getAddress().city())
                .streetName(facility.getAddress().streetName())
                .streetNumber(facility.getAddress().streetNumber())
                .postCode(facility.getAddress().postCode().value())
                .build();

        List<String> sports =
                facility.getAvailableSports().stream().map(Sport::toString).toList();

        return FacilityJpaEntity.builder()
                .id(facility.getId().value())
                .name(facility.getName())
                .latitude(facility.getCoordinates().latitude())
                .longitude(facility.getCoordinates().longitude())
                .address(address)
                .sports(sports)
                .build();
    }

    public Facility toDomain(FacilityJpaEntity entity) {
        Address address = new Address(
                entity.getAddress().getStreetName(),
                entity.getAddress().getStreetNumber(),
                new PostCode(entity.getAddress().getPostCode()),
                entity.getAddress().getCity());

        Set<Sport> sports = entity.getSports().stream().map(Sport::valueOf).collect(Collectors.toSet());

        return new Facility(
                new FacilityId(entity.getId()),
                entity.getName(),
                address,
                new Coordinates(entity.getLatitude(), entity.getLongitude()),
                sports);
    }
}
