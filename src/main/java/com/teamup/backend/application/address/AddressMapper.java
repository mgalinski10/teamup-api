package com.teamup.backend.application.address;

import com.teamup.backend.domain.model.address.Address;

public class AddressMapper {
    public AddressMapper() {}
    ;

    public static AddressDto toDto(Address address) {
        return new AddressDto(
                address.streetName(), address.streetNumber(), address.postCode().value(), address.city());
    }

    public static Address toDomain(AddressDto dto) {
        throw new UnsupportedOperationException("NYI");
    }
}
