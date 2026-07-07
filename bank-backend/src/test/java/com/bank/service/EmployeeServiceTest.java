package com.bank.service;

import com.bank.exception.BusinessException;
import com.bank.exception.ResourceNotFoundException;
import com.bank.mapper.EmployeeMapper;
import com.bank.model.dto.request.CreateEmployeeRequest;
import com.bank.model.dto.response.EmployeeResponse;
import com.bank.model.entity.Branch;
import com.bank.model.entity.Employee;
import com.bank.model.enums.EmployeeStatus;
import com.bank.repository.BranchRepository;
import com.bank.repository.EmployeeRepository;
import com.bank.util.EmployeeCodeGenerator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock EmployeeRepository    employeeRepository;
    @Mock BranchRepository      branchRepository;
    @Mock EmployeeMapper        employeeMapper;
    @Mock EmployeeCodeGenerator codeGenerator;

    @InjectMocks EmployeeServiceImpl employeeService;

    private Employee employee;
    private EmployeeResponse employeeResponse;
    private final UUID employeeId = UUID.randomUUID();

    @BeforeEach
    void setUp() {
        employee = new Employee();
        employee.setEmployeeCode("EMP001234");
        employee.setEmail("jane@bank.com");
        employee.setFirstName("Jane");
        employee.setLastName("Doe");
        employee.setEmpStatus(EmployeeStatus.ACTIVE);

        employeeResponse = new EmployeeResponse(
                employeeId, "EMP001234", "Jane", "Doe", "Jane Doe",
                "jane@bank.com", null, "Teller", "Operations",
                null, null, null, LocalDate.now(), EmployeeStatus.ACTIVE, null, null
        );
    }

    @Test
    void create_success() {
        var request = new CreateEmployeeRequest(
                "Jane", "Doe", "jane@bank.com", null, "Teller", "Operations", null, LocalDate.now()
        );

        when(employeeRepository.existsByEmail("jane@bank.com")).thenReturn(false);
        when(employeeMapper.toEntity(request)).thenReturn(employee);
        when(codeGenerator.generate()).thenReturn("EMP001234");
        when(employeeRepository.existsByEmployeeCode("EMP001234")).thenReturn(false);
        when(employeeRepository.save(employee)).thenReturn(employee);
        when(employeeMapper.toResponse(employee)).thenReturn(employeeResponse);

        var result = employeeService.create(request);

        assertThat(result.email()).isEqualTo("jane@bank.com");
        assertThat(result.employeeCode()).isEqualTo("EMP001234");
        verify(employeeRepository).save(employee);
    }

    @Test
    void create_duplicateEmail_throws() {
        var request = new CreateEmployeeRequest(
                "Jane", "Doe", "jane@bank.com", null, null, null, null, null
        );
        when(employeeRepository.existsByEmail("jane@bank.com")).thenReturn(true);

        assertThatThrownBy(() -> employeeService.create(request))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("jane@bank.com");
    }

    @Test
    void delete_softDeletes() {
        when(employeeRepository.findById(employeeId)).thenReturn(Optional.of(employee));
        when(employeeRepository.save(employee)).thenReturn(employee);

        employeeService.delete(employeeId);

        assertThat(employee.getEmpStatus()).isEqualTo(EmployeeStatus.TERMINATED);
        verify(employeeRepository).save(employee);
    }

    @Test
    void findById_notFound_throws() {
        var id = UUID.randomUUID();
        when(employeeRepository.findById(id)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> employeeService.findById(id))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
