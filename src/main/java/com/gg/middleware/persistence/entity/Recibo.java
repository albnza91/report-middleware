package com.gg.middleware.persistence.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@Entity
@Table(name = "TBL_RECIBOS", schema = "USR")
public class Recibo {

    @Id
    private Long id;

    @Column(name = "NRO_RECIBO", nullable = false)
    private Long nroRecibo;

    @JoinColumn(name = "ID_CLIENTE", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY)
    private Cliente cliente;

    @JoinColumn(name = "ID_TALONARIO", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY)
    private Talonario idTalonario;

    @Column(nullable = false)
    private LocalDate fecha;

    @Column(name = "TOTAL_RECIBO", nullable = false)
    private BigDecimal totalRecibo;

    @Column(nullable = false, length = 1)
    private String estado;

    @Column(name = "USUARIO_ALTA", nullable = false)
    private String usuarioAlta;

    @Column(name = "FECHA_ALTA", nullable = false)
    private LocalDateTime fechaAlta;

    @Column(name = "USUARIO_MODIFICACION")
    private String usuarioModificacion;

    @Column(name = "FECHA_MODIFICACION")
    private LocalDateTime fechaModificacion;

    @OneToMany(mappedBy = "recibo", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<ReciboDetalle> detalles = new ArrayList<>();
}
