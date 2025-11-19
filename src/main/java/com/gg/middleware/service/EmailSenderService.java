package com.gg.middleware.service;

import com.gg.middleware.dto.EmailRequestDTO;

public interface EmailSenderService {
    void sendEmail(EmailRequestDTO emailRequestDTO);
}
