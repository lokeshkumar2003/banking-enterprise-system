package com.bank.service;

import com.bank.model.dto.request.CreateEmployeeRequest;
import com.bank.model.dto.request.UpdateEmployeeRequest;
import com.bank.model.dto.response.EmployeeResponse;
import com.bank.model.dto.response.PageResponse;
import com.bank.model.enums.EmployeeStatus;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface EmployeeService {

    EmployeeResponse create(CreateEmployeeRequest request);

    EmployeeResponse findById(UUID id);

    PageResponse<EmployeeResponse> search(String query, UUID branchId, EmployeeStatus status, String department, Pageable pageable);

    EmployeeResponse update(UUID id, UpdateEmployeeRequest request);

    void delete(UUID id);
}
