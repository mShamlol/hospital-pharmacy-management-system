package com.hospital.pharmacy.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.hospital.pharmacy.entity.Staff;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class EmailService {

    private static final Logger logger = LoggerFactory.getLogger(EmailService.class);

    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String senderEmail;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendWelcomeEmail(Staff staff) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setFrom(senderEmail);
        message.setTo(staff.getEmail());
        message.setSubject("Welcome to Hospital Pharmacy Management System");

        message.setText(
            "Welcome to Hospital Pharmacy Management System\n\n" +
            "Hello, " + staff.getFullName() + "!\n\n" +
            "Welcome to the Hospital Pharmacy Management System.\n\n" +
            "Your staff account has been successfully created.\n\n" +
            "Email: " + staff.getEmail() + "\n" +
            "Role: " + staff.getRole() + "\n\n" +
            "You can now log in using the credentials provided to you by your administrator.\n\n" +
            "We wish you a great experience!\n\n" +
            "Hospital Pharmacy Management Team"
        );

        try {
            mailSender.send(message);
        } catch (MailException e) {
            logger.error("Could not send welcome email to {}", staff.getEmail(), e);
        }
    }
}
