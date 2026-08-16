package com.banking.transactionservice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * transactions
 * - id (PK, UUID)
 * - transaction_ref (unique)
 * - source_account_id
 * - destination_account_id (nullable, for deposit/withdraw)
 * - amount (DECIMAL 19,4)
 * - transaction_type (ENUM: DEPOSIT, WITHDRAWAL, TRANSFER)
 * - status (ENUM: PENDING, SUCCESS, FAILED, REVERSED)
 * - description
 * - created_at
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Entity
@EntityListeners(AuditingEntityListener.class)
public class Transactions {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String transactionRef;
    private String sourceAccountNumber;
    private String destinationAccountNumber;
    private BigDecimal amount;
    @Enumerated(EnumType.ORDINAL)
    private TransactionType transactionType;
    @Enumerated(EnumType.ORDINAL)
    private Status status;
    @CreatedDate
    @Column(nullable = false,updatable = false)
    private LocalDateTime createdAt;


}
