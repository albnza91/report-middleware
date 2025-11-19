package com.gg.middleware.repository.service;

import com.gg.middleware.dto.OrdenCompraDetalleItem;
import com.gg.middleware.enums.EstadosCRUD;
import com.gg.middleware.exception.MiddlewareException;
import com.gg.middleware.persistence.entity.OrdenCompra;
import com.gg.middleware.persistence.entity.OrdenCompraDetalle;
import com.gg.middleware.repository.OrdenCompraDetalleRepository;
import com.gg.middleware.repository.OrdenCompraRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static com.gg.middleware.enums.EstadosCRUD.ELIMINAR;

@Service
@RequiredArgsConstructor
public class OrdenCompraService {

    private final OrdenCompraRepository repository;
    private final OrdenCompraDetalleRepository detalleRepository;

    @Transactional(readOnly = true)
    public OrdenCompra getById(Long id){
        return repository.findByIdAndEstado(id,"A")
                .orElseThrow(() -> new MiddlewareException("La orden de compra nro: "+id+" no fue encontrada o no existe"));
    }

    @Transactional(readOnly = true)
    public List<OrdenCompraDetalle> getDetalleByOrdenCompraId(Long id){
        return detalleRepository.findByOCIdAndEstadoNoEqual(id, ELIMINAR.getCodigo());
    }

    @Transactional(readOnly = true)
    public List<OrdenCompraDetalleItem> getDetalleOC(Long id){
        return detalleRepository.findByOCIdAndEstado(id, ELIMINAR.getCodigo());
    }
}
