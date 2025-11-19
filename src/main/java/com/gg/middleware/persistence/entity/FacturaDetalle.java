package com.gg.middleware.persistence.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import com.gg.middleware.persistence.id.FacturaDetalleId;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Representa la tabla TBL_FACTURAS_DETALLE de la base de datos.
 */
@NoArgsConstructor
@Data
@Entity
@Table(name = "TBL_FACTURAS_DETALLE", schema = "USR")
@JacksonXmlRootElement(localName = "item")
public class FacturaDetalle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private FacturaDetalleId id;

    // --- Relaciones (Foreign Keys) ---

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("idFactura") // Mapea el atributo 'idFactura' de la clase FacturaDetalleId
    @JoinColumn(name = "ID_FACTURA")
    @JsonBackReference
    private Factura factura;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_ARTICULO", nullable = false)
    private Articulos articulo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_IVA", nullable = false)
    private Iva iva;

    // --- Columnas de la tabla ---

    @Column(name = "CANTIDAD", precision = 5, scale = 2, nullable = false)
    private BigDecimal cantidad;

    @Column(name = "PRECIO_UNITARIO", precision = 11, scale = 2, nullable = false)
    private BigDecimal precioUnitario;

    @Column(name = "MONTO_EXENTA", precision = 11, scale = 2, nullable = false)
    private BigDecimal montoExenta;

    @Column(name = "MONTO_GRAVADA", precision = 11, scale = 2, nullable = false)
    private BigDecimal montoGravada;

    @Column(name = "MONTO_IVA", precision = 11, scale = 2, nullable = false)
    private BigDecimal montoIva;

    @Column(name = "MONTO_FACTURA", precision = 11, scale = 2, nullable = false)
    private BigDecimal montoFactura;

    @Column(name = "ESTADO", length = 1, nullable = false)
    private String estado;

    // --- Campos de Auditoría ---

    @Column(name = "USUARIO_ALTA", length = 50, nullable = false, updatable = false)
    private String usuarioAlta;

    @Column(name = "FECHA_ALTA", nullable = false, updatable = false)
    private LocalDateTime fechaAlta;

    @Column(name = "USUARIO_MODIFICACION", length = 50)
    private String usuarioModificacion;

    @Column(name = "FECHA_MODIFICACION")
    private LocalDateTime fechaModificacion;
}
