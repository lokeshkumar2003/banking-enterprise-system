package com.bank.mapper;

import com.bank.model.dto.response.TransactionResponse;
import com.bank.model.entity.Transaction;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper
public interface TransactionMapper {

    @Mapping(target = "accountId", source = "account.id")
    @Mapping(target = "accountNumber", source = "account.accountNumber")
    @Mapping(target = "referenceAccountId", source = "referenceAccount.id")
    @Mapping(target = "referenceAccountNumber", source = "referenceAccount.accountNumber")
    TransactionResponse toResponse(Transaction transaction);
}
