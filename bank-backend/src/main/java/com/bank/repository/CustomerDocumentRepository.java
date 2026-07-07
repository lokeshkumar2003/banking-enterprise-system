package com.bank.repository;

import com.bank.model.entity.CustomerDocument;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface CustomerDocumentRepository extends JpaRepository<CustomerDocument, UUID> {
    List<CustomerDocument> findByCustomerId(UUID customerId);
}
