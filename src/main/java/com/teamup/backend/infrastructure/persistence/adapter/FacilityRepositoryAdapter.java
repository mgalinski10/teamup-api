package com.teamup.backend.infrastructure.persistence.adapter;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.teamup.backend.domain.model.facility.Facility;
import com.teamup.backend.domain.model.facility.FacilityId;
import com.teamup.backend.domain.repository.FacilityRepository;
import com.teamup.backend.infrastructure.persistence.mapper.FacilityMapper;
import com.teamup.backend.infrastructure.persistence.repository.FacilityJpaRepository;

@Repository
public class FacilityRepositoryAdapter implements FacilityRepository {

    private final FacilityJpaRepository facilityJpaRepository;
    private final FacilityMapper facilityMapper;

    public FacilityRepositoryAdapter(FacilityJpaRepository facilityJpaRepository, FacilityMapper facilityMapper) {
        this.facilityJpaRepository = facilityJpaRepository;
        this.facilityMapper = facilityMapper;
    }

    @Override
    public void save(Facility facility) {
        facilityJpaRepository.save(facilityMapper.toEntity(facility));
    }

    @Override
    public Optional<Facility> findById(FacilityId facilityId) {
        return facilityJpaRepository.findById(facilityId.value()).map(facilityMapper::toDomain);
    }

    @Override
    public List<Facility> findAll() {
        return facilityJpaRepository.findAll().stream()
                .map(facilityMapper::toDomain)
                .toList();
    }

    @Override
    public void delete(FacilityId facilityId) {
        facilityJpaRepository.deleteById(facilityId.value());
    }
}
