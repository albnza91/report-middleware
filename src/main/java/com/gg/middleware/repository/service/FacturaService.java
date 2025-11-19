package com.gg.middleware.repository.service;

import com.gg.middleware.persistence.entity.Factura;
import com.gg.middleware.exception.MiddlewareException;
import com.gg.middleware.repository.FacturaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class FacturaService {

    private final FacturaRepository repository;

    @Transactional(readOnly = true)
    public Factura getFacturaById(long id){
        return repository.findById(id)
                .orElseThrow(() -> new MiddlewareException(
                        String.format("No se encontro factura con id: %s",id)));
    }

}
