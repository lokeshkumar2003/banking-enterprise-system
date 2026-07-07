package com.bank.model.dto.request;

import com.bank.model.enums.AccountStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateAccountStatusRequest(
        @NotNull(message = "Status is required")
        AccountStatus status
) {}
