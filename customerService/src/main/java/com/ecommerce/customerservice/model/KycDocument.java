package com.ecommerce.customerservice.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *  kyc_documents
 *  - id (PK)
 *  - customer_id (FK -> customers.id)
 *  - doc_type (ENUM: PAN, AADHAAR, PASSPORT, etc.)
 *  - doc_number
 *  - doc_url
 *  - verified (boolean)
 */
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Data
public class KycDocument {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Enumerated(EnumType.STRING)
    private DocType docType;
    private String docNumber;
    private boolean verified;

    @JsonIgnore
    @OneToOne(mappedBy = "kycDocument")
    private Customer customer;
}
