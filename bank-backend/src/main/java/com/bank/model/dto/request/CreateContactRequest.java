package com.bank.model.dto.request;

import com.bank.model.enums.ContactType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateContactRequest(
        @NotNull(message = "Contact type is required")
        ContactType contactType,

        @NotBlank(message = "Value is required")
        @Size(max = 255)
        String value,

        boolean primary
) {}
