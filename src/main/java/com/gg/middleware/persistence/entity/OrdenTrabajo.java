package com.gg.middleware.persistence.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@Entity
@Table(name = "TBL_ORDENES_TRABAJO", schema = "USR")
@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
public class OrdenTrabajo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JoinColumn(name = "ID_TECNICO", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY)
    private Usuario tecnico;

    @JoinColumn(name = "ID_VEHICULO", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY)
    private Vehiculo vehiculo;

    @Column(name = "FECHA", nullable = false)
    private LocalDate fecha;

    @Column(name = "DESCRIPCION", length = 500)
    private String descripcion;

    @Column(name = "ESTADO", length = 20, nullable = false)
    private String estado;

    @Column(name = "USUARIO_ALTA", length = 50, nullable = false)
    private String usuarioAlta;

    @Column(name = "FECHA_ALTA", nullable = false)
    private LocalDate fechaAlta;

    @Column(name = "USUARIO_MODIFICACION", length = 50)
    private String usuarioModificacion;

    @Column(name = "FECHA_MODIFICACION")
    private LocalDate fechaModificacion;

    @JoinColumn(name = "ID_PRESUPUESTO")
    @ManyToOne(fetch = FetchType.LAZY)
    private Presupuesto presupuesto;

    @OneToMany(mappedBy = "ordenTrabajo", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<OrdenTrabajoDetalle> detalles = new ArrayList<>();

}