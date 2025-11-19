package com.gg.middleware.controller;

import com.gg.middleware.dto.EmailRequestDTO;
import com.gg.middleware.service.EmailSenderService;
import jakarta.mail.MessagingException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/email")
@RequiredArgsConstructor
public class EmailController {

    private final EmailSenderService emailSenderService;

    @PostMapping(value = "/send", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> sendEmail(@Valid @RequestBody EmailRequestDTO emailRequestDTO) {
        emailSenderService.sendEmail(emailRequestDTO);
        return ResponseEntity.ok(Map.of("message", "Email enviado correctamente"));
    }
}
