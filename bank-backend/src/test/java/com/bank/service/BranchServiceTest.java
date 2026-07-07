package com.bank.service;

import com.bank.exception.BusinessException;
import com.bank.exception.ResourceNotFoundException;
import com.bank.mapper.BranchMapper;
import com.bank.model.dto.request.CreateBranchRequest;
import com.bank.model.dto.request.UpdateBranchRequest;
import com.bank.model.dto.response.BranchResponse;
import com.bank.model.entity.Branch;
import com.bank.model.enums.BranchType;
import com.bank.repository.BranchRepository;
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

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BranchServiceTest {

    @Mock BranchRepository branchRepository;
    @Mock BranchMapper     branchMapper;

    @InjectMocks BranchServiceImpl branchService;

    private Branch branch;
    private BranchResponse branchResponse;

    @BeforeEach
    void setUp() {
        branch = new Branch();
        branch.setCode("BR001");
        branch.setName("Main Branch");
        branch.setBranchType(BranchType.BRANCH);

        branchResponse = new BranchResponse(
                UUID.randomUUID(), "BR001", "Main Branch", BranchType.BRANCH,
                null, "New York", null, null, "US", null, null, null,
                true,  // active
                null, null
        );
    }

    @Test
    void create_success() {
        var request = new CreateBranchRequest("BR001", "Main Branch", BranchType.BRANCH,
                null, "New York", null, null, null, null, null);

        when(branchRepository.existsByCode("BR001")).thenReturn(false);
        when(branchMapper.toEntity(request)).thenReturn(branch);
        when(branchRepository.save(branch)).thenReturn(branch);
        when(branchMapper.toResponse(branch)).thenReturn(branchResponse);

        var result = branchService.create(request);

        assertThat(result.code()).isEqualTo("BR001");
        verify(branchRepository).save(branch);
    }

    @Test
    void create_duplicateCode_throws() {
        var request = new CreateBranchRequest("BR001", "Main Branch", null,
                null, null, null, null, null, null, null);
        when(branchRepository.existsByCode("BR001")).thenReturn(true);

        assertThatThrownBy(() -> branchService.create(request))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("BR001");
    }

    @Test
    void findById_notFound_throws() {
        var id = UUID.randomUUID();
        when(branchRepository.findById(id)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> branchService.findById(id))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void search_delegatesToRepository() {
        var page = new PageImpl<>(List.of(branch));
        when(branchRepository.search(null, null, Pageable.unpaged())).thenReturn(page);
        when(branchMapper.toResponse(branch)).thenReturn(branchResponse);

        var result = branchService.search(null, null, Pageable.unpaged());

        assertThat(result.content()).hasSize(1);
    }

    @Test
    void delete_notFound_throws() {
        var id = UUID.randomUUID();
        when(branchRepository.existsById(id)).thenReturn(false);

        assertThatThrownBy(() -> branchService.delete(id))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
