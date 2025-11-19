package com.gg.middleware.persistence.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gg.middleware.persistence.id.OrdenTrabajoDetalleId;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
@Table(name = "TBL_ORDENES_TRABAJO_DETALLE", schema = "USR")
@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
public class OrdenTrabajoDetalle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private OrdenTrabajoDetalleId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("idOrdenTrabajo")
    @JoinColumn(name = "ID_ORDEN_TRABAJO", nullable = false)
    @JsonBackReference
    private OrdenTrabajo ordenTrabajo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_ARTICULO", nullable = false)
    private Articulos articulo;

    @Column(name = "CANTIDAD", nullable = false)
    private Integer cantidad;

    @Column(name = "ESTADO", length = 1, nullable = false)
    private String estado;

    @Column(name = "USUARIO_ALTA", length = 50, nullable = false)
    private String usuarioAlta;

    @Column(name = "FECHA_ALTA", nullable = false)
    private LocalDateTime fechaAlta;

    @Column(name = "USUARIO_MODIFICACION", length = 50)
    private String usuarioModificacion;

    @Column(name = "FECHA_MODIFICACION")
    private LocalDateTime fechaModificacion;
}