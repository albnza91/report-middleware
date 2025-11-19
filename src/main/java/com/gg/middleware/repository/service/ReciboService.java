package com.gg.middleware.repository.service;

import com.gg.middleware.persistence.entity.Recibo;
import com.gg.middleware.exception.MiddlewareException;
import com.gg.middleware.repository.ReciboRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ReciboService {

    private final ReciboRepository reciboRepository;

    @Transactional(readOnly = true)
    public Recibo getById(Long id) {
        return reciboRepository.findById(id)
                .orElseThrow(() -> new MiddlewareException("Recibo no encontrado con id: " + id));
    }

    @Transactional(readOnly = true)
    public Recibo getByNumero(Long numero) {
        return reciboRepository.findByNroRecibo(numero)
                .orElseThrow(() -> new MiddlewareException(String.format("Numero de recibo no encontrado: %d", numero)));
    }
}
