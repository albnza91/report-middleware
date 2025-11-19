package com.gg.middleware.repository;

import com.gg.middleware.dto.OrdenCompraDetalleItem;
import com.gg.middleware.persistence.entity.OrdenCompraDetalle;
import com.gg.middleware.persistence.id.OrdenCompraDetalleId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface OrdenCompraDetalleRepository extends JpaRepository<OrdenCompraDetalle, OrdenCompraDetalleId> {

    @Query(value = """
            SELECT ocd
            FROM OrdenCompraDetalle ocd
            JOIN ocd.ordenCompra oc
            WHERE oc.id = :ordenCompraId
            AND ocd.estado != :estado
            """)
    List<OrdenCompraDetalle> findByOCIdAndEstadoNoEqual(@Param("ordenCompraId") Long ordenCompraId,
                                                        @Param("estado") String estado);

    @Query(value = """
            SELECT new com.gg.middleware.dto.OrdenCompraDetalleItem(ocd.articulos.id,
                                                                    ocd.articulos.descripcion,
                                                                    ocd.cantidadPedido,
                                                                    ocd.usuarioAlta,
                                                                    ocd.fechaAlta,
                                                                    ocd.usuarioModificacion,
                                                                    ocd.fechaModificacion
                                                                    )
            FROM OrdenCompraDetalle ocd
            JOIN ocd.ordenCompra oc
            WHERE oc.id = :ordenCompraId
            AND ocd.estado != :estado
            """)
    List<OrdenCompraDetalleItem> findByOCId(@Param("ordenCompraId") Long ordenCompraId,
                                                                @Param("estado") String estado);

    @Query(value = """
            SELECT new com.gg.middleware.dto.OrdenCompraDetalleItem(ocd.articulos.id,
                                                                    ocd.articulos.descripcion,
                                                                    ocd.cantidadPedido,
                                                                    ocd.precioUnitario,
                                                                    ocd.montoCompra
                                                                    )
            FROM OrdenCompraDetalle ocd
            JOIN ocd.ordenCompra oc
            WHERE oc.id = :ordenCompraId
            AND ocd.estado != :estado
            """)
    List<OrdenCompraDetalleItem> findByOCIdAndEstado(@Param("ordenCompraId") Long ordenCompraId,
                                            @Param("estado") String estado);
}
