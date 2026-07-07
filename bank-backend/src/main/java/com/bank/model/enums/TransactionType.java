package com.bank.model.enums;

public enum TransactionType {
    DEPOSIT,       // credit — money coming in
    WITHDRAWAL,    // debit  — money going out
    TRANSFER_OUT,  // debit  — money sent to another account
    TRANSFER_IN    // credit — money received from another account
}
