package com.Harsh.Bill.Generate.Service;

import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.io.File;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender javaMailSender;

    @Value("${mail.from}")
    private String from;

    @Value("${mail.to}")
    private String to;

    public void sendEmail(File file) {
        try {
            System.out.println("🔥 Email Sending...");
            System.out.println("FROM: " + from);
            System.out.println("TO: " + to);

            MimeMessage message = javaMailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            helper.setFrom(from);
            helper.setTo(to);
            helper.setSubject("📦 Stock Report CSV");
            helper.setText("Attached is the latest stock report.");

            FileSystemResource attachment = new FileSystemResource(file);
            helper.addAttachment(file.getName(), attachment);

            javaMailSender.send(message);

            System.out.println("✅ Email Sent Successfully");

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error sending email: " + e.getMessage());
        }
    }
}