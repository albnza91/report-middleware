package com.gg.middleware.persistence.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gg.middleware.persistence.id.FacturaDetalleId;
import com.gg.middleware.persistence.id.OrdenCompraDetalleId;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
@Table(name = "TBL_ORDENES_COMPRAS_DET", schema = "USR")
@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
public class OrdenCompraDetalle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private OrdenCompraDetalleId id;

    // --- Relaciones (Foreign Keys) ---

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("idOrdenCompra")
    @JoinColumn(name = "ID_ORDEN_COMPRA")
    @JsonBackReference
    private OrdenCompra ordenCompra;

    @JoinColumn(name = "ID_ARTICULO")
    @ManyToOne
    private Articulos articulos;

    @Column(name = "CANTIDAD_PEDIDO")
    private Integer cantidadPedido;

    @Column(name = "CANTIDAD_RECEPCIONADO")
    private Integer cantidadRecepcionado;

    private char recepcionado;

    private String estado;

    @Column(name = "USUARIO_ALTA")
    private String usuarioAlta;

    @Column(name = "fecha_alta")
    private LocalDateTime fechaAlta;

    @Column(name = "usuario_modificacion")
    private String usuarioModificacion;

    @Column(name = "fecha_modificacion")
    private LocalDateTime fechaModificacion;

    @Column(name = "PRECIO_UNITARIO")
    private BigDecimal precioUnitario;

    @Column(name = "MONTO_EXENTA")
    private BigDecimal montoExenta;

    @Column(name = "MONTO_GRAVADA")
    private BigDecimal montoGravada;

    @Column(name = "MONTO_IVA")
    private BigDecimal montoIva;

    @Column(name = "MONTO_COMPRA")
    private BigDecimal montoCompra;
}