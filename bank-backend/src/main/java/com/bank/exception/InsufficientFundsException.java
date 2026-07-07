package com.bank.exception;

import java.math.BigDecimal;

public class InsufficientFundsException extends RuntimeException {

    public InsufficientFundsException(String accountNumber, BigDecimal balance, BigDecimal requested) {
        super("Insufficient funds in account %s. Balance: %s, Requested: %s"
                .formatted(accountNumber, balance, requested));
    }
}
