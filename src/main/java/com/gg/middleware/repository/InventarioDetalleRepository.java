package com.gg.middleware.repository;

import com.gg.middleware.dto.InventarioDetalleItem;
import com.gg.middleware.persistence.entity.InventarioDetalle;
import com.gg.middleware.persistence.id.InventarioDetalleId;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface InventarioDetalleRepository extends JpaRepository<InventarioDetalle, InventarioDetalleId> {

    Page<InventarioDetalle> findByInventarioId(long inventarioId, Pageable page);

    List<InventarioDetalle> findByInventarioId(long inventarioId);

    @Query("""
            SELECT new com.gg.middleware.dto.InventarioDetalleItem(
            ind.articulo.id,
            ind.articulo.descripcion,
            ind.cantidadSistema,
            ind.cantidadInventario,
            ind.estado,
            ind.usuarioAlta,
            ind.fechaAlta,
            ind.usuarioModificacion,
            ind.fechaModificacion,
            ind.cantidadDisponible)
            FROM InventarioDetalle ind
            WHERE ind.inventario.id = :inventarioId
            """)
    List<InventarioDetalleItem> findAllByInventarioId(@Param("inventarioId") long inventarioId);

}
