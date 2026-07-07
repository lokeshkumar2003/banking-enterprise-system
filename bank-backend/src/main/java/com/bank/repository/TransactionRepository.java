package com.bank.repository;

import com.bank.model.entity.Transaction;
import com.bank.model.enums.TransactionType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, UUID> {

    Page<Transaction> findByAccountId(UUID accountId, Pageable pageable);

    Page<Transaction> findByAccountIdAndTransactionTypeIn(UUID accountId, List<TransactionType> types, Pageable pageable);

    boolean existsByReferenceNumber(String referenceNumber);
}
