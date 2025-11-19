package com.gg.middleware.repository;

import com.gg.middleware.persistence.entity.Articulos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ArticulosRespository extends JpaRepository<Articulos, Long> {
    // Aquí puedes agregar métodos personalizados si es necesario
}
