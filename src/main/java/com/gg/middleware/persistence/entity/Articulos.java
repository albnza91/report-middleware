package com.gg.middleware.persistence.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
@Table(name = "TBL_ARTICULOS", schema = "USR")
@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
public class Articulos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "DESCRIPCION", nullable = false, length = 255)
    private String descripcion;

    @Column(name = "PRECIO_VENTA", nullable = false, precision = 12, scale = 0)
    private BigDecimal precioVenta;

    @Column(name = "PRECIO_COMPRA", nullable = false, precision = 12, scale = 0)
    private BigDecimal precioCompra;

    @Column(name = "STOCK_MINIMO", nullable = false)
    private Integer stockMinimo;

    @Column(name = "STOCK_MAXIMO", nullable = false)
    private Integer stockMaximo;

    @Column(name = "ESTADO", nullable = false, length = 1)
    private String estado = "A";

    @Column(name = "USUARIO_ALTA", nullable = false, length = 50)
    private String usuarioAlta = "DEMO";

    @Column(name = "FECHA_ALTA", nullable = false)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm")
    private LocalDateTime fechaAlta;

    @Column(name = "USUARIO_MODIFICACION", length = 50)
    private String usuarioModificacion;

    @Column(name = "FECHA_MODIFICACION")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm")
    private LocalDateTime fechaModificacion;
}
