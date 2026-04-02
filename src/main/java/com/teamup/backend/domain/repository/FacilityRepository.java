package com.teamup.backend.domain.repository;

import java.util.List;
import java.util.Optional;

import com.teamup.backend.domain.model.facility.Facility;
import com.teamup.backend.domain.model.facility.FacilityId;

public interface FacilityRepository {
    void save(Facility facility);

    Optional<Facility> findById(FacilityId facilityId);

    List<Facility> findAll();

    void delete(FacilityId facilityId);
}
