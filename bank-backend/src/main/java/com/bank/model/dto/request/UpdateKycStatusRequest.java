package com.bank.model.dto.request;

import com.bank.model.enums.KycStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateKycStatusRequest(
        @NotNull(message = "KYC status is required")
        KycStatus kycStatus
) {}
