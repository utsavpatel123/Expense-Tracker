package com.expensetracker.Utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
public class MailUtils {

    @Autowired
    private JavaMailSender mailSender;

    public void sendOtpEmail(String toEmail, String otp) {

        SimpleMailMessage mailMessage = new SimpleMailMessage();
        mailMessage.setFrom("utsavp377@gmail.com");
        mailMessage.setTo(toEmail);
        mailMessage.setSubject("Hello User,");
        mailMessage.setText(
                        "Hello User,\n\n" +
                        "Your One-Time Password (OTP) is: " + otp + "\n\n" +
                        "This OTP is valid for 5 minutes only. Do not share it with anyone."
                        );

        mailSender.send(mailMessage);

    }

}
