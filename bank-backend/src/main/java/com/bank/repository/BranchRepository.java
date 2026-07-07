package com.bank.repository;

import com.bank.model.entity.Branch;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface BranchRepository extends JpaRepository<Branch, UUID> {

    boolean existsByCode(String code);

    Optional<Branch> findByCode(String code);

    @Query("""
            SELECT b FROM Branch b
            WHERE (:query IS NULL
                   OR LOWER(b.name) LIKE LOWER(CONCAT('%', :query, '%'))
                   OR LOWER(b.code) LIKE LOWER(CONCAT('%', :query, '%'))
                   OR LOWER(b.city) LIKE LOWER(CONCAT('%', :query, '%')))
            AND (:isActive IS NULL OR b.active = :isActive)
            """)
    Page<Branch> search(
            @Param("query") String query,
            @Param("isActive") Boolean isActive,
            Pageable pageable
    );
}
