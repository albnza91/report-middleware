package com.gg.middleware.repository;

import com.gg.middleware.persistence.entity.OrdenCompra;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OrdenCompraRepository extends JpaRepository<OrdenCompra, Long> {

    Optional<OrdenCompra> findByIdAndEstado(Long id, String estado);
}
