package com.gg.middleware.repository.service;

import com.gg.middleware.persistence.entity.Cobros;
import com.gg.middleware.repository.CobrosRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CobrosService {

    private final CobrosRepository repository;

    public List<Cobros> getByFactura(Long facturaId){
        return repository.findByFacturaId(facturaId);
    }
}
