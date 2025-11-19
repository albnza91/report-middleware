package com.gg.middleware.persistence.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.gg.middleware.persistence.id.InventarioDetalleId;
import com.gg.middleware.persistence.id.OrdenTrabajoDetalleId;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@NoArgsConstructor
@Data
@Entity
@Table(name = "TBL_INVENTARIOS_DETALLE", schema = "USR")
public class InventarioDetalle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private InventarioDetalleId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("idInventario")
    @JoinColumn(name = "ID_INVENTARIO", nullable = false)
    @JsonBackReference
    private Inventario inventario;

    @JoinColumn(name = "ID_ARTICULO")
    @ManyToOne(fetch = FetchType.LAZY)
    private Articulos articulo;

    private long cantidadSistema;

    private long cantidadInventario;

    private String estado;

    private String usuarioAlta;

    private LocalDateTime fechaAlta;

    private String usuarioModificacion;

    private LocalDateTime fechaModificacion;

    private long cantidadDisponible;

    private long cantidadReservada;
}