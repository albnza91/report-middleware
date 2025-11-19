package com.gg.middleware.repository.service;

import com.gg.middleware.dto.InventarioDetalleItem;
import com.gg.middleware.persistence.entity.InventarioDetalle;
import com.gg.middleware.repository.InventarioDetalleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InventarioDetalleService {

    private final InventarioDetalleRepository repository;

    @Transactional(readOnly = true)
    public Page<InventarioDetalle> getDetalleByInventarioId(long idInventario, Pageable page){
        return repository.findByInventarioId(idInventario,page);
    }

    @Transactional(readOnly = true)
    public List<InventarioDetalleItem> getDetalleByInventarioId(long idInventario){
        return repository.findAllByInventarioId(idInventario);
    }
}
