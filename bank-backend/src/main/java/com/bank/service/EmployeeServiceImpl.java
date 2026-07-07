package com.bank.service;

import com.bank.exception.BusinessException;
import com.bank.exception.ResourceNotFoundException;
import com.bank.mapper.EmployeeMapper;
import com.bank.model.dto.request.CreateEmployeeRequest;
import com.bank.model.dto.request.UpdateEmployeeRequest;
import com.bank.model.dto.response.EmployeeResponse;
import com.bank.model.dto.response.PageResponse;
import com.bank.model.enums.EmployeeStatus;
import com.bank.repository.BranchRepository;
import com.bank.repository.EmployeeRepository;
import com.bank.util.EmployeeCodeGenerator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository    employeeRepository;
    private final BranchRepository      branchRepository;
    private final EmployeeMapper        employeeMapper;
    private final EmployeeCodeGenerator codeGenerator;

    @Override
    @Transactional
    public EmployeeResponse create(CreateEmployeeRequest request) {
        log.info("Creating employee with email: {}", request.email());

        if (employeeRepository.existsByEmail(request.email())) {
            throw new BusinessException("Employee already exists with email: " + request.email());
        }

        var employee = employeeMapper.toEntity(request);

        // generate unique employee code
        String code;
        do { code = codeGenerator.generate(); }
        while (employeeRepository.existsByEmployeeCode(code));
        employee.setEmployeeCode(code);

        if (request.branchId() != null) {
            var branch = branchRepository.findById(request.branchId())
                    .orElseThrow(() -> new ResourceNotFoundException("Branch", request.branchId()));
            employee.setBranch(branch);
        }

        var saved = employeeRepository.save(employee);
        log.info("Employee created: {} ({})", saved.getId(), saved.getEmployeeCode());
        return employeeMapper.toResponse(saved);
    }

    @Override
    public EmployeeResponse findById(UUID id) {
        return employeeRepository.findById(id)
                .map(employeeMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Employee", id));
    }

    @Override
    public PageResponse<EmployeeResponse> search(String query, UUID branchId, EmployeeStatus status, String department, Pageable pageable) {
        return PageResponse.from(
                employeeRepository.search(query, branchId, status, department, pageable)
                        .map(employeeMapper::toResponse)
        );
    }

    @Override
    @Transactional
    public EmployeeResponse update(UUID id, UpdateEmployeeRequest request) {
        log.info("Updating employee: {}", id);
        var employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee", id));

        employeeMapper.updateEntity(request, employee);

        if (request.branchId() != null) {
            var branch = branchRepository.findById(request.branchId())
                    .orElseThrow(() -> new ResourceNotFoundException("Branch", request.branchId()));
            employee.setBranch(branch);
        }

        return employeeMapper.toResponse(employeeRepository.save(employee));
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        log.info("Terminating employee: {}", id);
        var employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee", id));
        // ponytail: soft delete via status, banking records require audit trail
        employee.setEmpStatus(EmployeeStatus.TERMINATED);
        employeeRepository.save(employee);
    }
}
