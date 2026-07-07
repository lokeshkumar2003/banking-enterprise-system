package com.bank.model.dto.response;

import com.bank.model.enums.ContactType;

import java.util.UUID;

public record CustomerContactResponse(
        UUID id,
        ContactType contactType,
        String value,
        boolean primary
) {}
