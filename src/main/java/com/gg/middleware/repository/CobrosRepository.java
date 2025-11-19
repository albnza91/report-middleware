package com.gg.middleware.repository;

import com.gg.middleware.persistence.entity.Cobros;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CobrosRepository extends JpaRepository<Cobros,Long> {

    List<Cobros> findByFacturaId(Long facturaId);
}
