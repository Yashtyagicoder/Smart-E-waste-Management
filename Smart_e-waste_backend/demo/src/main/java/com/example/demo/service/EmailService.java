package com.example.demo.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendOtpEmail(String to, String otp) {

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("E-Waste Pickup OTP Verification");
        message.setText(
                "Your OTP for e-waste pickup verification is: " + otp +
                "\n\nDo not share this OTP with anyone."
        );

        mailSender.send(message);
    }
}
