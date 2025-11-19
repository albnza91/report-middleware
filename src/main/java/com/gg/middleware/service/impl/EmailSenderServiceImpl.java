package com.gg.middleware.service.impl;

import com.gg.middleware.dto.EmailRequestDTO;
import com.gg.middleware.service.EmailSenderService;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailSenderServiceImpl implements EmailSenderService {

    private final JavaMailSender javaMailSender;
    private final TemplateEngine templateEngine;

    @Override
    public void sendEmail(EmailRequestDTO emailRequestDTO) {
        log.info("\nEmail body:\n{}",emailRequestDTO);
        sendEmailTool(emailRequestDTO);

    }

    private void sendEmailTool(EmailRequestDTO email) {
        boolean send = false;
        MimeMessage message = javaMailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message);
        Context context = new Context();
        context.setVariable("header","Registro realizado con éxito. Bienvenido!!!");
        context.setVariable("message",email.getBody());
        context.setVariable("link",email.getUrl());
        try {
            helper.setTo(email.getPara());
            String htmlContent = templateEngine.process("email-template.html", context);
            helper.setText(htmlContent, true);
            helper.setSubject(email.getAsunto());
            javaMailSender.send(message);
            send = true;
            log.info("Mail enviado!");
        } catch (MessagingException e) {
            log.error("\nHubo un error al enviar el mail", e);
            throw new RuntimeException("No se pudo enviar el mail");
        }
        //return send;
    }
}
