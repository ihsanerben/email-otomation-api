package com.ihsan.email_otomation_api.campaign;

import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Service
public class EmailService {
    private final JavaMailSender mailSender;
    private final String from;

    public EmailService(JavaMailSender mailSender, @Value("${spring.mail.username}") String from) {
        this.mailSender = mailSender;
        this.from = from;
    }

    public SendResult send(CampaignRequest request, byte[] cv, String filename) {
        int sent = 0;
        int failed = 0;
        List<String> failedRecipients = new ArrayList<>();

        for (int i = 0; i < request.recipients().size(); i++) {
            try {
                MimeMessage message = mailSender.createMimeMessage();
                MimeMessageHelper helper = new MimeMessageHelper(message, true, StandardCharsets.UTF_8.name());
                helper.setFrom(from);
                helper.setTo(request.recipients().get(i));
                helper.setSubject(request.subject());
                helper.setText(request.body(), false);
                helper.addAttachment(filename, () -> new java.io.ByteArrayInputStream(cv), "application/pdf");
                mailSender.send(message);
                sent++;
            } catch (Exception exception) {
                failed++;
                failedRecipients.add(request.recipients().get(i));
            }

            if (i < request.recipients().size() - 1) {
                try {
                    Thread.sleep(request.delaySeconds() * 1_000L);
                } catch (InterruptedException exception) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
        return new SendResult(request.recipients().size(), sent, failed, failedRecipients);
    }
}
