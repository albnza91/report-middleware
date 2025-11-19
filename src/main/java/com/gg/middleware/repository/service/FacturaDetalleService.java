package com.gg.middleware.repository.service;

import com.gg.middleware.dto.InformeVentaProductosDTO;
import com.gg.middleware.repository.FacturaDetalleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FacturaDetalleService {

    private final FacturaDetalleRepository repository;

    public List<InformeVentaProductosDTO> detalleVentas(LocalDate fecjaInicio, LocalDate fechaFin){
        return repository.getDetalleVentas(fecjaInicio,fechaFin);
    }
}
