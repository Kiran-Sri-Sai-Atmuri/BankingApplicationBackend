package com.ecommerce.accountservice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * accounts
 * - id (PK, UUID)
 * - account_number (unique)
 * - customer_id (FK -> Customer Service, logical)
 * - account_type (ENUM: SAVINGS, CURRENT, FD)
 * - balance (DECIMAL 19,4)
 * - currency (default INR/USD)
 * - status (ENUM: ACTIVE, FROZEN, CLOSED)
 * - branch_code
 * - created_at, updated_at
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@EntityListeners(AuditingEntityListener.class)
@Builder
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long customerId;
    private String accountNumber;
    private BigDecimal balance;
    private String branchCode;
    @Enumerated(EnumType.STRING)
    private Status status;
    @Enumerated(EnumType.STRING)
    private AccountType accountType;
    @Builder.Default
    @Enumerated(EnumType.STRING)
    private Currency currency = Currency.INR;
    @CreatedDate
    @Column(nullable = false,updatable = false)
    private LocalDateTime createdAt;
    @LastModifiedDate
    @Column(insertable = false)
    private LocalDateTime updatedAt;
    @OneToOne(mappedBy = "account")
    private AccountHolder accountHolder;

}
