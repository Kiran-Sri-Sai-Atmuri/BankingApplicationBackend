package com.banking.notificationservice.service;

import com.banking.notificationservice.dto.LoanAppliedNotification;
import com.banking.notificationservice.modal.Notification;
import com.banking.notificationservice.modal.NotificationStatus;
import com.banking.notificationservice.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public void saveLoanAppliedNotification(LoanAppliedNotification request){
        Notification  notification = Notification.builder()
                .customerId(request.customerId())
                .status(NotificationStatus.SENT)
                .info("Loan applied notification for customer with id : "+request.customerId())
                .build();

        notificationRepository.save(notification);
    }

    public void saveLoanApprovedNotification(LoanAppliedNotification request){
        Notification  notification = Notification.builder()
                .customerId(request.customerId())
                .status(NotificationStatus.SENT)
                .info("Loan approved notification for customer with id : "+request.customerId())
                .build();

        notificationRepository.save(notification);
    }
}
