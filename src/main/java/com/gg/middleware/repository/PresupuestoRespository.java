package com.gg.middleware.repository;

import com.gg.middleware.persistence.entity.Presupuesto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PresupuestoRespository extends JpaRepository<Presupuesto, Long> {

    // Aquí puedes agregar métodos específicos para manejar Presupuestos si es necesario
    // Por ejemplo, encontrar presupuestos por año, estado, etc.
}
