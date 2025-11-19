package com.gg.middleware.persistence.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.gg.middleware.persistence.id.CierreCajaId;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@NoArgsConstructor
@Data
@Entity
@Table(name = "TBL_CIERRES_CAJA", schema = "USR")
public class CierreCaja {

    @EmbeddedId
    private CierreCajaId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("idHabilitacionCaja") // Mapea el atributo 'idFactura' de la clase FacturaDetalleId
    @JoinColumn(name = "ID_HABILITACION_CAJA")
    @JsonBackReference
    private HabilitacionCaja habilitacionCaja;

    @JoinColumn(name = "ID_FORMA_PAGO")
    @ManyToOne(fetch = FetchType.LAZY)
    private FormaPago formaPago;

    private BigDecimal monto;

    private char estado;

    @Column(name = "USUARIO_ALTA")
    private String usuarioAlta;

    @Column(name = "FECHA_ALTA")
    private LocalDateTime fechaAlta;

    @Column(name = "USUARIO_MODIFICACION")
    private String usuarioModificacion;

    @Column(name = "FECHA_MODIFICACION")
    private LocalDateTime fechaModificacion;
}
