package com.ecommerce.accountservice.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

/**
 * account_holders   -- supports joint accounts
 * - id (PK)
 * - account_id (FK -> accounts.id)
 * - customer_id
 * - relationship_type (PRIMARY, JOINT)
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Builder
public class AccountHolder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long customerId;

    @Enumerated(EnumType.STRING)
    private RelationshipType relationshipType;
    @OneToOne
    @JoinColumn(name = "account_id")
    @JsonIgnore
    private Account account;

}
