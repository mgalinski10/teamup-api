package com.teamup.backend.application.facility;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.support.PageableExecutionUtils;

import com.teamup.backend.application.facility.dto.FacilityDto;
import com.teamup.backend.application.facility.mapper.FacilityMapper;
import com.teamup.backend.domain.repository.FacilityRepository;

public class FacilityService {
    private final FacilityRepository facilityRepository;

    public FacilityService(FacilityRepository facilityRepository) {
        this.facilityRepository = facilityRepository;
    }

    /**
     * For MVP implemented in-memory filter. Can be slow with large sets of data.
     * Also, it breaks one of the DDD rule, because class is using Page<T> from springframework module.
     */
    public Page<FacilityDto> getAllFacilities(Pageable pageable, String name) {
        List<FacilityDto> filtered = facilityRepository.findAll().stream()
                .filter((f -> name == null || f.getName().contains(name)))
                .map(FacilityMapper::toDto)
                .toList();

        return PageableExecutionUtils.getPage(filtered, pageable, filtered::size);
    }
}
