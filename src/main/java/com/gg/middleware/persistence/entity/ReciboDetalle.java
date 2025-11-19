package com.gg.middleware.persistence.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.gg.middleware.persistence.id.ReciboDetalleId;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@NoArgsConstructor
@Data
@Entity
@Table(name = "TBL_RECIBOS_DETALLE", schema = "USR")
public class ReciboDetalle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private ReciboDetalleId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("idRecibo") // Mapea el atributo 'idRecibo' de la clase FacturaDetalleId
    @JoinColumn(name = "ID_RECIBO")
    @JsonBackReference
    private Recibo recibo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_FACTURA", nullable = false)
    private Factura factura;

    @Column(name = "MONTO", nullable = false)
    private Double monto;

    @Column(name = "ESTADO", nullable = false, length = 1)
    private String estado;

    // --- Campos de Auditoría ---
    @Column(name = "USUARIO_ALTA", nullable = false, length = 50, updatable = false)
    private String usuarioAlta;

    @Column(name = "FECHA_ALTA", nullable = false, updatable = false)
    private LocalDateTime fechaAlta;

    @Column(name = "USUARIO_MODIFICACION", length = 50)
    private String usuarioModificacion;

    @Column(name = "FECHA_MODIFICACION")
    private LocalDateTime fechaModificacion;
}

