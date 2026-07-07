package com.bank.repository;

import com.bank.model.entity.Customer;
import com.bank.model.enums.CustomerType;
import com.bank.model.enums.KycStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, UUID> {

    Optional<Customer> findByEmail(String email);

    boolean existsByEmail(String email);

    @Query("""
            SELECT c FROM Customer c
            WHERE (:query IS NULL
                   OR LOWER(c.firstName) LIKE LOWER(CONCAT('%', :query, '%'))
                   OR LOWER(c.lastName)  LIKE LOWER(CONCAT('%', :query, '%'))
                   OR LOWER(c.email)     LIKE LOWER(CONCAT('%', :query, '%')))
            AND (:type     IS NULL OR c.customerType = :type)
            AND (:kycStatus IS NULL OR c.kycStatus   = :kycStatus)
            AND (:isActive IS NULL OR c.active     = :isActive)
            """)
    Page<Customer> search(
            @Param("query") String query,
            @Param("type") CustomerType type,
            @Param("kycStatus") KycStatus kycStatus,
            @Param("isActive") Boolean isActive,
            Pageable pageable
    );
}
