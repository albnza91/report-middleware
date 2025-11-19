package com.gg.middleware.persistence.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
@Table(name = "TBL_TALONARIOS", schema = "USR")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Talonario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "TIPO", nullable = false, length = 50)
    private String tipo;

    @Column(name = "PUNTO_EXPEDICION", length = 50)
    private String puntoExpedicion;

    @Column(name = "NUMERO_INICIAL", nullable = false)
    private Integer numeroInicial;

    @Column(name = "NUMERO_FINAL", nullable = false)
    private Integer numeroFinal;

    @Column(name = "NUMERO_ACTUAL", nullable = false)
    private Integer numeroActual;

    @Column(name = "TIMBRADO", length = 50)
    private String timbrado;

    @Column(name = "INICIO_VIGENCIA")
    private LocalDate inicioVigencia;

    @Column(name = "FIN_VIGENCIA")
    private LocalDate finVigencia;

    @Column(name = "ESTADO", nullable = false, length = 1)
    private String estado;

    @Column(name = "USUARIO_ALTA", nullable = false, length = 50, updatable = false)
    private String usuarioAlta;

    @Column(name = "FECHA_ALTA", nullable = false, updatable = false)
    private LocalDateTime fechaAlta;

    @Column(name = "USUARIO_MODIFICACION", length = 50)
    private String usuarioModificacion;

    @Column(name = "FECHA_MODIFICACION")
    private LocalDateTime fechaModificacion;
}