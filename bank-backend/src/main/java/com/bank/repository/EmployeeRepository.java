package com.bank.repository;

import com.bank.model.entity.Employee;
import com.bank.model.enums.EmployeeStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.UUID;

public interface EmployeeRepository extends JpaRepository<Employee, UUID> {

    boolean existsByEmail(String email);

    boolean existsByEmployeeCode(String employeeCode);

    @Query("""
            SELECT e FROM Employee e LEFT JOIN e.branch b
            WHERE (:query IS NULL
                   OR LOWER(e.firstName) LIKE LOWER(CONCAT('%', :query, '%'))
                   OR LOWER(e.lastName)  LIKE LOWER(CONCAT('%', :query, '%'))
                   OR LOWER(e.email)     LIKE LOWER(CONCAT('%', :query, '%'))
                   OR LOWER(e.employeeCode) LIKE LOWER(CONCAT('%', :query, '%')))
            AND (:branchId IS NULL OR e.branch.id = :branchId)
            AND (:status IS NULL OR e.empStatus = :status)
            AND (:department IS NULL OR LOWER(e.department) = LOWER(:department))
            """)
    Page<Employee> search(
            @Param("query") String query,
            @Param("branchId") UUID branchId,
            @Param("status") EmployeeStatus status,
            @Param("department") String department,
            Pageable pageable
    );
}
