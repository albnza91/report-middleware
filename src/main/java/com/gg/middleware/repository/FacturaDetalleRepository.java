package com.gg.middleware.repository;

import com.gg.middleware.dto.InformeVentaProductosDTO;
import com.gg.middleware.persistence.entity.FacturaDetalle;
import com.gg.middleware.persistence.id.FacturaDetalleId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface FacturaDetalleRepository extends JpaRepository<FacturaDetalle, FacturaDetalleId> {

    /**
     *
     * @param fechaInicio
     * @param fechaFin
     * @return List<InformeVentaProductoDTO>
     *     select
     *     from FacturaDetalle fd
     *     join Factura f on fd.factura.id = f.id
     *     join Talonario t on f.talonario.id = t.id
     *     join Articulos a on a.id = fd.articulo.id
     *     where f.fechaModificacion between
     */

    @Query(value = """
        SELECT
                    SUM(tfd.CANTIDAD)           AS cantidad,
                    ta.DESCRIPCION              AS descripcion,
                    TRUNC(tf.FECHA_MODIFICACION) AS fecha
        FROM
            TBL_FACTURAS_DETALLE tfd
        JOIN
            TBL_FACTURAS tf ON tfd.ID_FACTURA = tf.ID
        JOIN
            TBL_TALONARIOS tt ON tf.ID_TALONARIO = tt.ID
        JOIN
            TBL_ARTICULOS ta ON tfd.ID_ARTICULO = ta.ID
        WHERE
            tf.FECHA_MODIFICACION BETWEEN :fechaInicio AND :fechaFin
            AND tf.ESTADO = 'C'
            AND tt.TIPO = 'FAC'
        GROUP BY
            TRUNC(tf.FECHA_MODIFICACION),
            ta.ID,
            ta.DESCRIPCION
        ORDER BY
            TRUNC(tf.FECHA_MODIFICACION),
            ta.DESCRIPCION
        """, nativeQuery = true)
    List<InformeVentaProductosDTO> getDetalleVentasYFechas(@Param("fechaInicio") LocalDate fechaInicio,
                                                    @Param("fechaFin") LocalDate fechaFin);

    @Query(value = """
        SELECT
            ta.DESCRIPCION        AS descripcion,
            SUM(tfd.CANTIDAD)     AS cantidad
        FROM
            TBL_FACTURAS_DETALLE tfd
        JOIN
            TBL_FACTURAS tf ON tfd.ID_FACTURA = tf.id
        JOIN
            TBL_TALONARIOS tt ON tt.ID = tf.ID_TALONARIO
        JOIN
            TBL_ARTICULOS ta ON tfd.ID_ARTICULO = ta.ID
        WHERE
            tf.FECHA_MODIFICACION BETWEEN :fechaInicio AND :fechaFin
            AND tf.ESTADO = 'C'
            AND tt.TIPO = 'FAC'
        GROUP BY
            ta.ID,
            ta.DESCRIPCION
        ORDER BY
            cantidad DESC ,
            descripcion_producto;
        """, nativeQuery = true)
    List<InformeVentaProductosDTO> getDetalleVentas(@Param("fechaInicio") LocalDate fechaInicio,
                                                    @Param("fechaFin") LocalDate fechaFin);


}
