package com.bank.model.dto.request;

import com.bank.model.enums.AccountType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.util.UUID;

public record CreateAccountRequest(

        @NotNull(message = "Customer ID is required")
        UUID customerId,

        @NotNull(message = "Account type is required")
        AccountType accountType,

        @Pattern(regexp = "^[A-Z]{3}$", message = "Currency must be a 3-letter ISO code (e.g. USD)")
        String currency
) {
    // Normalize null → "USD" at construction time
    public CreateAccountRequest {
        currency = (currency == null) ? "USD" : currency;
    }
}
