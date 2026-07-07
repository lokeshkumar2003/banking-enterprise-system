package com.bank.service;

import com.bank.exception.BusinessException;
import com.bank.exception.ResourceNotFoundException;
import com.bank.mapper.BranchMapper;
import com.bank.model.dto.request.CreateBranchRequest;
import com.bank.model.dto.request.UpdateBranchRequest;
import com.bank.model.dto.response.BranchResponse;
import com.bank.model.dto.response.PageResponse;
import com.bank.repository.BranchRepository;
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
public class BranchServiceImpl implements BranchService {

    private final BranchRepository branchRepository;
    private final BranchMapper     branchMapper;

    @Override
    @Transactional
    public BranchResponse create(CreateBranchRequest request) {
        log.info("Creating branch with code: {}", request.code());
        if (branchRepository.existsByCode(request.code())) {
            throw new BusinessException("Branch already exists with code: " + request.code());
        }
        var branch = branchMapper.toEntity(request);
        return branchMapper.toResponse(branchRepository.save(branch));
    }

    @Override
    public BranchResponse findById(UUID id) {
        return branchRepository.findById(id)
                .map(branchMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Branch", id));
    }

    @Override
    public PageResponse<BranchResponse> search(String query, Boolean isActive, Pageable pageable) {
        return PageResponse.from(
                branchRepository.search(query, isActive, pageable).map(branchMapper::toResponse)
        );
    }

    @Override
    @Transactional
    public BranchResponse update(UUID id, UpdateBranchRequest request) {
        log.info("Updating branch: {}", id);
        var branch = branchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Branch", id));
        branchMapper.updateEntity(request, branch);
        return branchMapper.toResponse(branchRepository.save(branch));
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        log.info("Deleting branch: {}", id);
        if (!branchRepository.existsById(id)) {
            throw new ResourceNotFoundException("Branch", id);
        }
        branchRepository.deleteById(id);
    }
}
