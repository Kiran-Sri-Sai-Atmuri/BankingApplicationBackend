package com.banking.notificationservice.listener;


import com.banking.notificationservice.clients.CustomerClient;
import com.banking.notificationservice.dto.CustomerResponse;
import com.banking.notificationservice.dto.LoanAppliedNotification;
import com.banking.notificationservice.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class KafkaListening {

    private final JavaMailSender javaMailSender;
    private final CustomerClient customerClient;
    private final NotificationService notificationService;

    @KafkaListener(topics = "loan-applied",groupId = "loan-applied-group")
    public void appliedNotification(LoanAppliedNotification notification){
        CustomerResponse customer = customerClient.getCustomerById(notification.customerId());
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("a.kiransrisai@gmail.com");
        message.setTo(customer.email());
        message.setSubject("Loan Applied Successfully");
        message.setText("Hey "+customer.firstName()+" Your Loan had been applied successfully.It will be verified and approved soon.Thank you🙂");
        javaMailSender.send(message);
        log.info("Loan applied Notification sent successfully to {}",customer.firstName());
        notificationService.saveLoanAppliedNotification(notification);
    }

    @KafkaListener(topics = "loan-approved",groupId = "loan-approved-group")
    public void approvedNotification(LoanAppliedNotification notification){
        CustomerResponse customer = customerClient.getCustomerById(notification.customerId());
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("a.kiransrisai@gmail.com");
        message.setTo(customer.email());
        message.setSubject("Loan Approved Successfully");
        message.setText("Hey "+customer.firstName()+" Your Loan had been approved.Thank you🙂");
        javaMailSender.send(message);
        log.info("Loan approved Notification sent successfully to {}",customer.firstName());
        notificationService.saveLoanApprovedNotification(notification);
    }
}
