package com.gg.middleware.repository.service;

import com.gg.middleware.persistence.entity.OrdenTrabajo;
import com.gg.middleware.exception.MiddlewareException;
import com.gg.middleware.repository.OrdenTrabajoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class OrdenTrabajoService {

    private final OrdenTrabajoRepository repository;

    @Transactional(readOnly = true)
    public OrdenTrabajo getOTById(long id){
        return repository.findById(id)
                .orElseThrow(() -> new MiddlewareException(
                        String.format("No se encontro OT con id: %s",id)));
    }

}
