package com.bank.exception;

import java.util.UUID;

public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String resource, UUID id) {
        super("%s not found with id: %s".formatted(resource, id));
    }

    public ResourceNotFoundException(String resource, String field, String value) {
        super("%s not found with %s: %s".formatted(resource, field, value));
    }
}
