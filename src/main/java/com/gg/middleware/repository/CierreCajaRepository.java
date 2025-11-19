package com.gg.middleware.repository;

import com.gg.middleware.dto.CierreCajaItem;
import com.gg.middleware.persistence.entity.CierreCaja;
import com.gg.middleware.persistence.id.CierreCajaId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CierreCajaRepository extends JpaRepository<CierreCaja, CierreCajaId> {

    List<CierreCaja> findByHabilitacionCajaId(long habilitacionCajaId);

    @Query("""
    SELECT new com.gg.middleware.dto.CierreCajaItem(c)
    FROM CierreCaja c
    WHERE c.habilitacionCaja.id = :habilitacionCajaId
    AND c.estado != 'D'
    """)
    List<CierreCajaItem> findByHabilitacionCaja(@Param("habilitacionCajaId") long habilitacionCajaId);
}
