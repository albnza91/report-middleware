package com.gg.middleware.repository.service;

import com.gg.middleware.persistence.entity.Presupuesto;
import com.gg.middleware.exception.MiddlewareException;
import com.gg.middleware.repository.PresupuestoRespository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PresupuestoService {

    private final PresupuestoRespository repository;

    @Transactional(readOnly = true)
    public Presupuesto getPresupuestoById(long id){
        return repository.findById(id)
                .orElseThrow(() -> new MiddlewareException(
                        String.format("No se encontro presupuesto con id: %s",id)));
    }

}
