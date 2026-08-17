package com.banking.loanservice.modal;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * emi_schedule
 * - id (PK)
 * - loan_id (FK -> loans.id)
 * - installment_no
 * - due_date
 * - emi_amount
 * - principal_component
 * - interest_component
 * - paid (boolean)
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
public class EmiSchedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Integer installmentNo;
    private LocalDate dueDate;
    private BigDecimal emiAmount;
    private BigDecimal principalComponent;
    private BigDecimal interestComponent;
    private Boolean paid;
    @ManyToOne
    @JoinColumn(name = "loan_id")
    private Loan loan;

}
