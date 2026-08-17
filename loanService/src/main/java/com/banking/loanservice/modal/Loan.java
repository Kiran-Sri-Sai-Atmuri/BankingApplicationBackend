package com.banking.loanservice.modal;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * loans
 * - id (PK, UUID)
 * - customer_id
 * - account_id (disbursement account)
 * - loan_type (ENUM: PERSONAL, HOME, AUTO)
 * - principal_amount
 * - interest_rate
 * - tenure_months
 * - status (ENUM: APPLIED, APPROVED, REJECTED, ACTIVE, CLOSED)
 * - created_at
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@EntityListeners(AuditingEntityListener.class)
public class Loan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long customerId;
    private String accountNumber;
    @Enumerated(EnumType.STRING)
    private LoanType loanType;
    private BigDecimal principalAmount;
    private BigDecimal interestRate;
    private Integer tenureMonths;
    @Enumerated(EnumType.STRING)
    private Status status;
    @OneToMany(mappedBy = "loan")
    @Builder.Default
    private List<EmiSchedule> scheduleList = new ArrayList<>();
    @CreatedDate
    @Column(nullable = false,updatable = false)
    private LocalDateTime createdAt;
}
