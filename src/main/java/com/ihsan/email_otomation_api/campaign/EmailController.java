package com.ihsan.email_otomation_api.campaign;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;

@RestController
@RequestMapping("/api/emails")
@CrossOrigin(origins = "http://localhost:5174")
public class EmailController {
    private final EmailService emailService;

    public EmailController(EmailService emailService) {
        this.emailService = emailService;
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public SendResult send(@Valid @RequestPart("email") CampaignRequest request,
                           @RequestPart("cv") MultipartFile cv) {
        if (request.delaySeconds() < 1)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Bekleme süresi en az 1 saniye olmalı");
        if (!MediaType.APPLICATION_PDF_VALUE.equalsIgnoreCase(cv.getContentType()))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "CV PDF olmalı");
        try {
            String filename = cv.getOriginalFilename() == null ? "cv.pdf" : cv.getOriginalFilename();
            return emailService.send(request, cv.getBytes(), filename);
        } catch (IOException exception) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "CV okunamadı", exception);
        }
    }
}
