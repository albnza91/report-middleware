package com.gg.middleware.repository.service;

import com.gg.middleware.dto.CierreCajaItem;
import com.gg.middleware.exception.MiddlewareException;
import com.gg.middleware.persistence.entity.Factura;
import com.gg.middleware.repository.CierreCajaRepository;
import com.gg.middleware.repository.FacturaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CierreCajaService {

    private final CierreCajaRepository repository;

    @Transactional(readOnly = true)
    public List<CierreCajaItem> getCierreByHabilitacion(long id){
        return repository.findByHabilitacionCaja(id);
    }

}
