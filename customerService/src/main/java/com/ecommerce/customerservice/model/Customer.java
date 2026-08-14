package com.ecommerce.customerservice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * customers
 * - id (PK, UUID)
 * - first_name, last_name
 * - dob
 * - email (unique)
 * - phone (unique)
 * - national_id (unique)
 * - address_line1, address_line2, city, state, pincode, country
 * - kyc_status (ENUM: PENDING, VERIFIED, REJECTED)
 * - created_at, updated_at
 *
 * kyc_documents
 * - id (PK)
 * - customer_id (FK -> customers.id)
 * - doc_type (ENUM: PAN, AADHAAR, PASSPORT, etc.)
 * - doc_number
 * - doc_url
 * - verified (boolean)
 */
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Data
@EntityListeners(AuditingEntityListener.class)
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String keycloakId;
    private String firstName;
    private String lastName;
    private LocalDate dob;
    @Column(unique = true)
    private String email;
    @Column(unique = true)
    private String phone;
    @Column(unique = true)
    private String nationalId;
    @Builder.Default
    @OneToMany(mappedBy = "customer")
    private List<Address> address = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    private KycStatus kycStatus;
    @CreatedDate
    @Column(nullable = false,updatable = false)
    private LocalDateTime createdAt;
    @LastModifiedDate
    @Column(insertable = false)
    private LocalDateTime updatedAt;
    @OneToOne
    @JoinColumn(name = "kycDocument")
    private KycDocument kycDocument;

}
