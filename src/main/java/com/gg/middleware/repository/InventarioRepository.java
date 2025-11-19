package com.gg.middleware.repository;

import com.gg.middleware.persistence.entity.Inventario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventarioRepository extends JpaRepository<Inventario,Long> {
}
