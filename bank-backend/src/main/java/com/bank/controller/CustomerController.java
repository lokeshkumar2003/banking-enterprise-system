package com.bank.controller;

import com.bank.model.dto.request.*;
import com.bank.model.dto.response.*;
import com.bank.model.enums.CustomerType;
import com.bank.model.enums.KycStatus;
import com.bank.service.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
@Tag(name = "Customers", description = "Customer management")
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a new customer")
    public CustomerResponse create(@Valid @RequestBody CreateCustomerRequest request) {
        return customerService.create(request);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get customer by ID")
    public CustomerResponse findById(@PathVariable UUID id) {
        return customerService.findById(id);
    }

    @GetMapping
    @Operation(summary = "Search / list customers")
    public PageResponse<CustomerResponse> search(
            @RequestParam(required = false) String query,
            @RequestParam(required = false) CustomerType type,
            @RequestParam(required = false) KycStatus kycStatus,
            @RequestParam(required = false) Boolean isActive,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir
    ) {
        var sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        var pageable = PageRequest.of(page, size, sort);
        return (query == null && type == null && kycStatus == null && isActive == null)
                ? customerService.findAll(pageable)
                : customerService.search(query, type, kycStatus, isActive, pageable);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update customer details")
    public CustomerResponse update(@PathVariable UUID id, @Valid @RequestBody UpdateCustomerRequest request) {
        return customerService.update(id, request);
    }

    @PatchMapping("/{id}/kyc")
    @Operation(summary = "Update customer KYC status")
    public CustomerResponse updateKyc(@PathVariable UUID id, @Valid @RequestBody UpdateKycStatusRequest request) {
        return customerService.updateKycStatus(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete a customer")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        customerService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // ── Contacts ──────────────────────────────────────────

    @PostMapping("/{id}/contacts")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Add contact to customer")
    public CustomerContactResponse addContact(@PathVariable UUID id, @Valid @RequestBody CreateContactRequest request) {
        return customerService.addContact(id, request);
    }

    @GetMapping("/{id}/contacts")
    @Operation(summary = "List customer contacts")
    public List<CustomerContactResponse> getContacts(@PathVariable UUID id) {
        return customerService.getContacts(id);
    }

    @DeleteMapping("/{id}/contacts/{contactId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete customer contact")
    public ResponseEntity<Void> deleteContact(@PathVariable UUID id, @PathVariable UUID contactId) {
        customerService.deleteContact(id, contactId);
        return ResponseEntity.noContent().build();
    }

    // ── Addresses ─────────────────────────────────────────

    @PostMapping("/{id}/addresses")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Add address to customer")
    public CustomerAddressResponse addAddress(@PathVariable UUID id, @Valid @RequestBody CreateAddressRequest request) {
        return customerService.addAddress(id, request);
    }

    @GetMapping("/{id}/addresses")
    @Operation(summary = "List customer addresses")
    public List<CustomerAddressResponse> getAddresses(@PathVariable UUID id) {
        return customerService.getAddresses(id);
    }

    @DeleteMapping("/{id}/addresses/{addressId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete customer address")
    public ResponseEntity<Void> deleteAddress(@PathVariable UUID id, @PathVariable UUID addressId) {
        customerService.deleteAddress(id, addressId);
        return ResponseEntity.noContent().build();
    }

    // ── Documents ─────────────────────────────────────────

    @PostMapping("/{id}/documents")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Add document record to customer")
    public CustomerDocumentResponse addDocument(@PathVariable UUID id, @Valid @RequestBody CreateDocumentRequest request) {
        return customerService.addDocument(id, request);
    }

    @GetMapping("/{id}/documents")
    @Operation(summary = "List customer documents")
    public List<CustomerDocumentResponse> getDocuments(@PathVariable UUID id) {
        return customerService.getDocuments(id);
    }

    @DeleteMapping("/{id}/documents/{documentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete customer document")
    public ResponseEntity<Void> deleteDocument(@PathVariable UUID id, @PathVariable UUID documentId) {
        customerService.deleteDocument(id, documentId);
        return ResponseEntity.noContent().build();
    }
}
