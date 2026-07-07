package com.bank.model.dto.response;

import com.bank.model.enums.DocumentStatus;
import com.bank.model.enums.DocumentType;

import java.time.LocalDate;
import java.util.UUID;

public record CustomerDocumentResponse(
        UUID id,
        DocumentType documentType,
        String documentNumber,
        String fileName,
        DocumentStatus docStatus,
        LocalDate expiresAt
) {}
