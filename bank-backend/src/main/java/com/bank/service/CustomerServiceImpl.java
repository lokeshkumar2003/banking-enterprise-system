package com.bank.service;

import com.bank.exception.BusinessException;
import com.bank.exception.ResourceNotFoundException;
import com.bank.mapper.CustomerMapper;
import com.bank.model.dto.request.*;
import com.bank.model.dto.response.*;
import com.bank.model.enums.CustomerType;
import com.bank.model.enums.KycStatus;
import com.bank.repository.CustomerAddressRepository;
import com.bank.repository.CustomerContactRepository;
import com.bank.repository.CustomerDocumentRepository;
import com.bank.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository        customerRepository;
    private final CustomerContactRepository contactRepository;
    private final CustomerAddressRepository addressRepository;
    private final CustomerDocumentRepository documentRepository;
    private final CustomerMapper            customerMapper;

    // ── Core CRUD ──────────────────────────────────────────

    @Override
    @Transactional
    public CustomerResponse create(CreateCustomerRequest request) {
        log.info("Creating customer with email: {}", request.email());

        if (customerRepository.existsByEmail(request.email())) {
            throw new BusinessException("Customer already exists with email: " + request.email());
        }

        var customer = customerMapper.toEntity(request);
        if (request.customerType() != null) customer.setCustomerType(request.customerType());

        var saved = customerRepository.save(customer);
        log.info("Customer created: {}", saved.getId());
        return customerMapper.toResponse(saved);
    }

    @Override
    public CustomerResponse findById(UUID id) {
        return customerRepository.findById(id)
                .map(customerMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", id));
    }

    @Override
    public PageResponse<CustomerResponse> findAll(Pageable pageable) {
        return PageResponse.from(customerRepository.findAll(pageable).map(customerMapper::toResponse));
    }

    @Override
    public PageResponse<CustomerResponse> search(String query, CustomerType type, KycStatus kycStatus, Boolean isActive, Pageable pageable) {
        return PageResponse.from(
                customerRepository.search(query, type, kycStatus, isActive, pageable)
                        .map(customerMapper::toResponse)
        );
    }

    @Override
    @Transactional
    public CustomerResponse update(UUID id, UpdateCustomerRequest request) {
        log.info("Updating customer: {}", id);
        var customer = customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", id));
        customerMapper.updateEntity(request, customer);
        return customerMapper.toResponse(customerRepository.save(customer));
    }

    @Override
    @Transactional
    public CustomerResponse updateKycStatus(UUID id, UpdateKycStatusRequest request) {
        log.info("Updating KYC status for customer {} to {}", id, request.kycStatus());
        var customer = customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", id));
        customer.setKycStatus(request.kycStatus());
        return customerMapper.toResponse(customerRepository.save(customer));
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        log.info("Deleting customer: {}", id);
        if (!customerRepository.existsById(id)) {
            throw new ResourceNotFoundException("Customer", id);
        }
        customerRepository.deleteById(id);
    }

    // ── Contacts ───────────────────────────────────────────

    @Override
    @Transactional
    public CustomerContactResponse addContact(UUID customerId, CreateContactRequest request) {
        var customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", customerId));
        var contact = customerMapper.toContactEntity(request);
        contact.setCustomer(customer);
        return customerMapper.toContactResponse(contactRepository.save(contact));
    }

    @Override
    public List<CustomerContactResponse> getContacts(UUID customerId) {
        if (!customerRepository.existsById(customerId)) {
            throw new ResourceNotFoundException("Customer", customerId);
        }
        return contactRepository.findByCustomerId(customerId)
                .stream().map(customerMapper::toContactResponse).toList();
    }

    @Override
    @Transactional
    public void deleteContact(UUID customerId, UUID contactId) {
        var contact = contactRepository.findById(contactId)
                .orElseThrow(() -> new ResourceNotFoundException("CustomerContact", contactId));
        if (!contact.getCustomer().getId().equals(customerId)) {
            throw new BusinessException("Contact does not belong to customer");
        }
        contactRepository.delete(contact);
    }

    // ── Addresses ──────────────────────────────────────────

    @Override
    @Transactional
    public CustomerAddressResponse addAddress(UUID customerId, CreateAddressRequest request) {
        var customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", customerId));
        var address = customerMapper.toAddressEntity(request);
        address.setCustomer(customer);
        return customerMapper.toAddressResponse(addressRepository.save(address));
    }

    @Override
    public List<CustomerAddressResponse> getAddresses(UUID customerId) {
        if (!customerRepository.existsById(customerId)) {
            throw new ResourceNotFoundException("Customer", customerId);
        }
        return addressRepository.findByCustomerId(customerId)
                .stream().map(customerMapper::toAddressResponse).toList();
    }

    @Override
    @Transactional
    public void deleteAddress(UUID customerId, UUID addressId) {
        var address = addressRepository.findById(addressId)
                .orElseThrow(() -> new ResourceNotFoundException("CustomerAddress", addressId));
        if (!address.getCustomer().getId().equals(customerId)) {
            throw new BusinessException("Address does not belong to customer");
        }
        addressRepository.delete(address);
    }

    // ── Documents ──────────────────────────────────────────

    @Override
    @Transactional
    public CustomerDocumentResponse addDocument(UUID customerId, CreateDocumentRequest request) {
        var customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", customerId));
        var doc = customerMapper.toDocumentEntity(request);
        doc.setCustomer(customer);
        return customerMapper.toDocumentResponse(documentRepository.save(doc));
    }

    @Override
    public List<CustomerDocumentResponse> getDocuments(UUID customerId) {
        if (!customerRepository.existsById(customerId)) {
            throw new ResourceNotFoundException("Customer", customerId);
        }
        return documentRepository.findByCustomerId(customerId)
                .stream().map(customerMapper::toDocumentResponse).toList();
    }

    @Override
    @Transactional
    public void deleteDocument(UUID customerId, UUID documentId) {
        var doc = documentRepository.findById(documentId)
                .orElseThrow(() -> new ResourceNotFoundException("CustomerDocument", documentId));
        if (!doc.getCustomer().getId().equals(customerId)) {
            throw new BusinessException("Document does not belong to customer");
        }
        documentRepository.delete(doc);
    }
}
