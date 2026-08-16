package com.banking.transactionservice.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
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
 * ledger_entries        -- double-entry bookkeeping
 * - id (PK)
 * - transaction_id (FK -> transactions.id)
 * - account_id
 * - entry_type (ENUM: DEBIT, CREDIT)
 * - amount
 * - balance_after
 * - created_at
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Entity
@EntityListeners(AuditingEntityListener.class)
public class LedgerEntries {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String accountNumber;
    @Enumerated(EnumType.ORDINAL)
    private EntryType entryType;
    private BigDecimal amount;
    private BigDecimal balanceAfter;
    @CreatedDate
    @Column(nullable = false,updatable = false)
    private LocalDateTime createdAt;
    private Long transactionId;
}
