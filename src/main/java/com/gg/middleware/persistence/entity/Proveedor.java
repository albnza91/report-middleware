package com.gg.middleware.persistence.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@NoArgsConstructor
@Data
@Entity
@Table(name = "TBL_PROVEEDORES", schema = "USR")
public class Proveedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @JoinColumn(name = "ID_PERSONA", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY)
    private Persona persona;

    @Column(name = "nombre_comercial")
    private String nombreComercial;

    private String estado;

    @Column(name = "usuario_alta")
    private String usuarioAlta;

    @Column(name = "fecha_alta")
    private LocalDateTime fechaAlta;

    @Column(name = "usuario_modificacion")
    private String usuarioModificacion;

    @Column(name = "fecha_modificacion")
    private LocalDateTime fechaModificacion;
}
