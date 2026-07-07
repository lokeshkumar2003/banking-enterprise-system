package com.bank.mapper;

import com.bank.model.dto.response.AccountResponse;
import com.bank.model.entity.Account;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper
public interface AccountMapper {

    @Mapping(target = "customerId", source = "customer.id")
    @Mapping(target = "customerName",
            expression = "java(account.getCustomer().getFirstName() + \" \" + account.getCustomer().getLastName())")
    AccountResponse toResponse(Account account);
}
