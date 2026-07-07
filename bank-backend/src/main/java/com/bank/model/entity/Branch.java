package com.bank.model.entity;

import com.bank.model.enums.BranchType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "branches")
@Getter
@Setter
@NoArgsConstructor
public class Branch extends BaseEntity {

    @Column(nullable = false, unique = true, length = 20)
    private String code;

    @Column(nullable = false, length = 100)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private BranchType branchType = BranchType.BRANCH;

    @Column(length = 255)
    private String street;

    @Column(length = 100)
    private String city;

    @Column(length = 100)
    private String state;

    @Column(length = 20)
    private String postalCode;

    @Column(columnDefinition = "CHAR(2)", nullable = false, length = 2)
    private String country = "US";

    @Column(length = 20)
    private String phone;

    @Column(length = 255)
    private String email;

    // ponytail: plain UUID to avoid circular JPA relationship with Employee
    @Column(name = "manager_id")
    private UUID managerId;

    // Named 'active' to avoid Lombok setter naming issue with 'isActive'
    @Column(name = "is_active", nullable = false)
    private boolean active = true;

    @Version
    private Long version;
}
