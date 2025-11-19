package com.gg.middleware.persistence.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Representa la tabla TBL_IVA de la base de datos.
 */
@NoArgsConstructor
@Data
@Entity
@Table(name = "TBL_IVA", schema = "USR")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Iva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "DESCRIPCION", length = 255, nullable = false)
    private String descripcion;

    @Column(name = "VALOR", precision = 5, scale = 2, nullable = false)
    private Long valor;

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