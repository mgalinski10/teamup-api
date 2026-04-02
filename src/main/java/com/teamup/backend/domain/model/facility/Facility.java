package com.teamup.backend.domain.model.facility;

import java.util.Set;

import com.teamup.backend.domain.model.address.Address;
import com.teamup.backend.domain.model.sport.Sport;

public class Facility {
    private FacilityId id;
    private String name;
    private Address address;
    private Coordinates coordinates;
    private Set<Sport> availableSports;

    public Facility(FacilityId id, String name, Address address, Coordinates coordinates, Set<Sport> availableSports) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.coordinates = coordinates;
        this.availableSports = availableSports;
    }

    public FacilityId getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Address getAddress() {
        return address;
    }

    public Coordinates getCoordinates() {
        return coordinates;
    }

    public Set<Sport> getAvailableSports() {
        return availableSports;
    }
}
