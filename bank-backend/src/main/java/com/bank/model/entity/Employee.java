package com.bank.model.entity;

import com.bank.model.enums.EmployeeStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "employees")
@Getter
@Setter
@NoArgsConstructor
public class Employee extends BaseEntity {

    @Column(nullable = false, unique = true, length = 20)
    private String employeeCode;

    @Column(nullable = false, length = 100)
    private String firstName;

    @Column(nullable = false, length = 100)
    private String lastName;

    @Column(nullable = false, unique = true, length = 255)
    private String email;

    @Column(length = 20)
    private String phone;

    @Column(length = 100)
    private String position;

    @Column(length = 100)
    private String department;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "branch_id")
    private Branch branch;

    // Reference to auth.users/profiles — no JPA relationship across schema boundary
    @Column(name = "user_id")
    private UUID userId;

    private LocalDate hireDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "emp_status", nullable = false, length = 20)
    private EmployeeStatus empStatus = EmployeeStatus.ACTIVE;

    @Version
    private Long version;
}
