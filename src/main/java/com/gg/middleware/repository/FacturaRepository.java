package com.gg.middleware.repository;

import com.gg.middleware.persistence.entity.Factura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface FacturaRepository extends JpaRepository<Factura, Long> {

    @Query(value = """
            SELECT fac
            FROM Factura fac
            WHERE fac.talonario.tipo = :tipoTalonario
            AND fac.id = :id
            """)
    Optional<Factura> findByTipoTalonarioAndId(@Param("tipoTalonario") String tipoTalonario,
                                               @Param("id") Long id);
}
