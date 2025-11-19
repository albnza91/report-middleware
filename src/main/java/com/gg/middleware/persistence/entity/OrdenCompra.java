package com.gg.middleware.persistence.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
@Table(name = "TBL_ORDENES_COMPRAS", schema = "USR")
@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
public class OrdenCompra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JoinColumn(name = "ID_PROVEEDOR", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY)
    private Proveedor proveedor;

    @Column(name = "FECHA_OC")
    private LocalDateTime fechaOrdenCompra;

    private String estado;

    @Column(name = "USUARIO_ALTA")
    private String usuarioAlta;

    @Column(name = "fecha_alta")
    private LocalDateTime fechaAlta;

    @Column(name = "usuario_modificacion")
    private String usuarioModificacion;

    @Column(name = "fecha_modificacion")
    private LocalDateTime fechaModificacion;

    @Column(name = "TOTAL_EXENTA")
    private BigDecimal totalExenta;

    @Column(name = "TOTAL_GRAVADA")
    private BigDecimal totalGravada;

    @Column(name = "TOTAL_IVA")
    private BigDecimal totalIva;

    @Column(name = "TOTAL_COMPRA")
    private BigDecimal totalCompra;
}