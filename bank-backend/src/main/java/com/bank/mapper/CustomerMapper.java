package com.bank.mapper;

import com.bank.model.dto.request.CreateAddressRequest;
import com.bank.model.dto.request.CreateContactRequest;
import com.bank.model.dto.request.CreateCustomerRequest;
import com.bank.model.dto.request.CreateDocumentRequest;
import com.bank.model.dto.request.UpdateCustomerRequest;
import com.bank.model.dto.response.CustomerAddressResponse;
import com.bank.model.dto.response.CustomerContactResponse;
import com.bank.model.dto.response.CustomerDocumentResponse;
import com.bank.model.dto.response.CustomerResponse;
import com.bank.model.entity.Customer;
import com.bank.model.entity.CustomerAddress;
import com.bank.model.entity.CustomerContact;
import com.bank.model.entity.CustomerDocument;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface CustomerMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "accounts", ignore = true)
    @Mapping(target = "contacts", ignore = true)
    @Mapping(target = "addresses", ignore = true)
    @Mapping(target = "documents", ignore = true)
    @Mapping(target = "kycStatus", ignore = true)
    @Mapping(target = "active", ignore = true)
    @Mapping(target = "version", ignore = true)
    Customer toEntity(CreateCustomerRequest request);

    @Mapping(target = "fullName", expression = "java(customer.getFirstName() + \" \" + customer.getLastName())")
    CustomerResponse toResponse(Customer customer);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "email", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "accounts", ignore = true)
    @Mapping(target = "contacts", ignore = true)
    @Mapping(target = "addresses", ignore = true)
    @Mapping(target = "documents", ignore = true)
    @Mapping(target = "customerType", ignore = true)
    @Mapping(target = "kycStatus", ignore = true)
    @Mapping(target = "active", ignore = true)
    @Mapping(target = "version", ignore = true)
    void updateEntity(UpdateCustomerRequest request, @MappingTarget Customer customer);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "customer", ignore = true)
    CustomerContact toContactEntity(CreateContactRequest request);

    CustomerContactResponse toContactResponse(CustomerContact contact);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "customer", ignore = true)
    CustomerAddress toAddressEntity(CreateAddressRequest request);

    CustomerAddressResponse toAddressResponse(CustomerAddress address);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "customer", ignore = true)
    @Mapping(target = "docStatus", ignore = true)
    CustomerDocument toDocumentEntity(CreateDocumentRequest request);

    CustomerDocumentResponse toDocumentResponse(CustomerDocument document);
}
