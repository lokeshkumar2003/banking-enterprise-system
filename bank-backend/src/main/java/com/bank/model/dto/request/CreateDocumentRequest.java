package com.bank.model.dto.request;

import com.bank.model.enums.DocumentType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record CreateDocumentRequest(
        @NotNull(message = "Document type is required")
        DocumentType documentType,

        @Size(max = 100)
        String documentNumber,

        @Size(max = 255)
        String fileName,

        LocalDate expiresAt
) {}
