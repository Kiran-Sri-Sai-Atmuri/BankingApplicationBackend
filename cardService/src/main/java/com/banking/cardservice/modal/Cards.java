package com.banking.cardservice.modal;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * cards
 * - id (PK, UUID)
 * - card_number (encrypted/tokenized)
 * - account_id (FK -> Account Service, logical)
 * - card_type (ENUM: DEBIT, CREDIT)
 * - expiry_date
 * - cvv_hash
 * - pin_hash
 * - daily_limit
 * - status (ENUM: ACTIVE, BLOCKED, EXPIRED)
 * - created_at
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@EntityListeners(AuditingEntityListener.class)
public class Cards {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long customerId;
    @Column(unique = true)
    private String cardNumber;
    private String accountNumber;
    @Enumerated(EnumType.STRING)
    private CardType cardType;
    private LocalDate expiryDate;
    @Column(unique = true)
    private Integer cvv;
    @Column(unique = true)
    private Integer pin;
    private BigDecimal dailyLimit;
    @Enumerated(EnumType.STRING)
    private Status status;
    @CreatedDate
    @Column(nullable = false,updatable = false)
    private LocalDateTime createdAt;
}
