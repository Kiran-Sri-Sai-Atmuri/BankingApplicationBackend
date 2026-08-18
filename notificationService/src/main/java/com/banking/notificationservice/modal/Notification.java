package com.banking.notificationservice.modal;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

/**
 * notifications
 * - id (PK)
 * - customer_id
 * - channel (ENUM: EMAIL, SMS, PUSH)
 * - template_code
 * - status (ENUM: SENT, FAILED)
 * - sent_at
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@EntityListeners(AuditingEntityListener.class)
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long customerId;
    @Enumerated(EnumType.ORDINAL)
    private NotificationStatus status;
    private String info;
    @CreatedDate
    @Column(nullable = false,updatable = false)
    private LocalDateTime sentAt;

}
