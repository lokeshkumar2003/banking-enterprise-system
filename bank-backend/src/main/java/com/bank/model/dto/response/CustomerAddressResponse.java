package com.bank.model.dto.response;

import com.bank.model.enums.AddressType;

import java.util.UUID;

public record CustomerAddressResponse(
        UUID id,
        AddressType addressType,
        String street,
        String city,
        String state,
        String postalCode,
        String country,
        boolean primary
) {}
