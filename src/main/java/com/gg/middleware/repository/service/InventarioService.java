package com.gg.middleware.repository.service;

import com.gg.middleware.exception.MiddlewareException;
import com.gg.middleware.persistence.entity.Inventario;
import com.gg.middleware.repository.InventarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class InventarioService {

    private final InventarioRepository repository;

    @Transactional(readOnly = true)
    public Inventario getById(long id){
        return repository.findById(id)
                .orElseThrow(() -> new MiddlewareException("Inventario no encontrado"));
    }
}
