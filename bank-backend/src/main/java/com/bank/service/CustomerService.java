package com.bank.service;

import com.bank.model.dto.request.*;
import com.bank.model.dto.response.*;
import com.bank.model.enums.CustomerType;
import com.bank.model.enums.KycStatus;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;

public interface CustomerService {

    CustomerResponse create(CreateCustomerRequest request);

    CustomerResponse findById(UUID id);

    PageResponse<CustomerResponse> findAll(Pageable pageable);

    PageResponse<CustomerResponse> search(String query, CustomerType type, KycStatus kycStatus, Boolean isActive, Pageable pageable);

    CustomerResponse update(UUID id, UpdateCustomerRequest request);

    CustomerResponse updateKycStatus(UUID id, UpdateKycStatusRequest request);

    void delete(UUID id);

    // contacts
    CustomerContactResponse addContact(UUID customerId, CreateContactRequest request);
    List<CustomerContactResponse> getContacts(UUID customerId);
    void deleteContact(UUID customerId, UUID contactId);

    // addresses
    CustomerAddressResponse addAddress(UUID customerId, CreateAddressRequest request);
    List<CustomerAddressResponse> getAddresses(UUID customerId);
    void deleteAddress(UUID customerId, UUID addressId);

    // documents
    CustomerDocumentResponse addDocument(UUID customerId, CreateDocumentRequest request);
    List<CustomerDocumentResponse> getDocuments(UUID customerId);
    void deleteDocument(UUID customerId, UUID documentId);
}
