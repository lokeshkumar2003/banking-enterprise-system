package com.bank.service;

import com.bank.exception.BusinessException;
import com.bank.exception.ResourceNotFoundException;
import com.bank.mapper.CustomerMapper;
import com.bank.model.dto.request.CreateCustomerRequest;
import com.bank.model.dto.request.UpdateCustomerRequest;
import com.bank.model.dto.response.CustomerResponse;
import com.bank.model.entity.Customer;
import com.bank.model.enums.CustomerType;
import com.bank.model.enums.KycStatus;
import com.bank.repository.CustomerAddressRepository;
import com.bank.repository.CustomerContactRepository;
import com.bank.repository.CustomerDocumentRepository;
import com.bank.repository.CustomerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {

    @Mock CustomerRepository         customerRepository;
    @Mock CustomerContactRepository  contactRepository;
    @Mock CustomerAddressRepository  addressRepository;
    @Mock CustomerDocumentRepository documentRepository;
    @Mock CustomerMapper             customerMapper;

    @InjectMocks CustomerServiceImpl customerService;

    private Customer customer;
    private CustomerResponse customerResponse;

    @BeforeEach
    void setUp() {
        customer = new Customer();
        customer.setEmail("john@example.com");
        customer.setFirstName("John");
        customer.setLastName("Doe");

        customerResponse = new CustomerResponse(
                UUID.randomUUID(), "john@example.com", "John", "Doe", "John Doe",
                null, null, null, null, CustomerType.INDIVIDUAL, KycStatus.PENDING,
                null, true, null, null
        );
    }

    @Test
    void create_success() {
        var request = new CreateCustomerRequest(
                "john@example.com", "John", "Doe", null, null, null, null, null, null);

        when(customerRepository.existsByEmail("john@example.com")).thenReturn(false);
        when(customerMapper.toEntity(request)).thenReturn(customer);
        when(customerRepository.save(customer)).thenReturn(customer);
        when(customerMapper.toResponse(customer)).thenReturn(customerResponse);

        var result = customerService.create(request);

        assertThat(result).isEqualTo(customerResponse);
        verify(customerRepository).save(customer);
    }

    @Test
    void create_duplicateEmail_throwsBusinessException() {
        var request = new CreateCustomerRequest(
                "john@example.com", "John", "Doe", null, null, null, null, null, null);

        when(customerRepository.existsByEmail("john@example.com")).thenReturn(true);

        assertThatThrownBy(() -> customerService.create(request))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("john@example.com");

        verify(customerRepository, never()).save(any());
    }

    @Test
    void findById_notFound_throwsResourceNotFoundException() {
        var id = UUID.randomUUID();
        when(customerRepository.findById(id)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> customerService.findById(id))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void findById_found_returnsResponse() {
        var id = UUID.randomUUID();
        when(customerRepository.findById(id)).thenReturn(Optional.of(customer));
        when(customerMapper.toResponse(customer)).thenReturn(customerResponse);

        var result = customerService.findById(id);
        assertThat(result).isEqualTo(customerResponse);
    }

    @Test
    void findAll_returnsMappedPage() {
        var page = new PageImpl<>(List.of(customer));
        when(customerRepository.findAll(any(Pageable.class))).thenReturn(page);
        when(customerMapper.toResponse(customer)).thenReturn(customerResponse);

        var result = customerService.findAll(Pageable.ofSize(20));

        assertThat(result.content()).hasSize(1);
        assertThat(result.totalElements()).isEqualTo(1);
    }

    @Test
    void update_notFound_throwsResourceNotFoundException() {
        var id = UUID.randomUUID();
        when(customerRepository.findById(id)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> customerService.update(id,
                new UpdateCustomerRequest(null, null, null, null, null, null, null)))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void delete_notFound_throwsResourceNotFoundException() {
        var id = UUID.randomUUID();
        when(customerRepository.existsById(id)).thenReturn(false);

        assertThatThrownBy(() -> customerService.delete(id))
                .isInstanceOf(ResourceNotFoundException.class);

        verify(customerRepository, never()).deleteById(any());
    }
}
