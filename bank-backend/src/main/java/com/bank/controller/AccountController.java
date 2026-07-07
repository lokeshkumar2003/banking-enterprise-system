package com.bank.controller;

import com.bank.model.dto.request.CreateAccountRequest;
import com.bank.model.dto.request.UpdateAccountStatusRequest;
import com.bank.model.dto.response.AccountResponse;
import com.bank.model.dto.response.PageResponse;
import com.bank.service.AccountService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
@Tag(name = "Accounts", description = "Bank account management")
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Open a new bank account")
    public AccountResponse create(@Valid @RequestBody CreateAccountRequest request) {
        return accountService.create(request);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get account by ID")
    public AccountResponse findById(@PathVariable UUID id) {
        return accountService.findById(id);
    }

    @GetMapping
    @Operation(summary = "List accounts (optionally filtered by customer)")
    public PageResponse<AccountResponse> findAll(
            @RequestParam(required = false) UUID customerId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ) {
        return accountService.findAll(customerId, PageRequest.of(page, size, Sort.by("createdAt").descending()));
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "Update account status (ACTIVE / INACTIVE / CLOSED)")
    public AccountResponse updateStatus(@PathVariable UUID id, @Valid @RequestBody UpdateAccountStatusRequest request) {
        return accountService.updateStatus(id, request);
    }
}
