package com.gg.middleware.persistence.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@NoArgsConstructor
@Data
@Entity
@Table(name = "TBL_HABILITACIONES_CAJA", schema = "USR")
public class HabilitacionCaja {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JoinColumn(name = "ID_USUARIO")
    @ManyToOne
    private Usuario usuario;

    @Column(name = "FEC_HABILITACION")
    private LocalDateTime fechaHabilitacion;

    @Column(name = "SALDO_INICIAL")
    private BigDecimal saldoInicial;

    private String estado;

    @Column(name = "FECHA_ALTA")
    private LocalDateTime fechaAlta;

    @Column(name = "USUARIO_MODIFICACION")
    private String usuarioModificacion;

    @Column(name = "FECHA_MODIFICACION")
    private LocalDateTime fechaModificacion;

    @Column(name = "FEC_CIERRE")
    private LocalDateTime fechaCierre;
}