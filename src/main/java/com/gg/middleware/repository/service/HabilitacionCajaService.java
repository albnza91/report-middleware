package com.gg.middleware.repository.service;

import com.gg.middleware.exception.MiddlewareException;
import com.gg.middleware.persistence.entity.HabilitacionCaja;
import com.gg.middleware.repository.HabilitacionCajaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class HabilitacionCajaService {

    private final HabilitacionCajaRepository repository;

    @Transactional(readOnly = true)
    public HabilitacionCaja getById(long id){
        return repository.findById(id)
                .orElseThrow(() -> new MiddlewareException("No se encuentra la apertura de caja solicitada"));
    }
}
