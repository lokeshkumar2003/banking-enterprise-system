package com.bank.service;

import com.bank.model.dto.request.CreateBranchRequest;
import com.bank.model.dto.request.UpdateBranchRequest;
import com.bank.model.dto.response.BranchResponse;
import com.bank.model.dto.response.PageResponse;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface BranchService {

    BranchResponse create(CreateBranchRequest request);

    BranchResponse findById(UUID id);

    PageResponse<BranchResponse> search(String query, Boolean isActive, Pageable pageable);

    BranchResponse update(UUID id, UpdateBranchRequest request);

    void delete(UUID id);
}
