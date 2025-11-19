package com.gg.middleware.persistence.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import com.gg.middleware.persistence.id.PresupuestoDetalleId;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
@Table(name = "TBL_PRESUPUESTOS_DETALLE", schema = "USR")
@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
@JacksonXmlRootElement(localName = "item")
public class PresupuestoDetalle {

    @EmbeddedId
    private PresupuestoDetalleId id;

    @ManyToOne(optional = false)
    @MapsId("idPresupuesto")
    @JoinColumn(name = "ID_PRESUPUESTO")
    @JsonBackReference
    private Presupuesto presupuesto;

    @ManyToOne(optional = false)
    @JoinColumn(name = "ID_ARTICULO", nullable = false)
    private Articulos articulo;

    @Column(name = "CANTIDAD", nullable = false)
    private Integer cantidad;

    @Column(name = "PRECIO", nullable = false, precision = 9, scale = 0)
    private BigDecimal precio;

    @Column(name = "ESTADO", nullable = false, length = 1)
    private String estado;

    @Column(name = "USUARIO_ALTA", nullable = false, length = 50)
    private String usuarioAlta = "DEMO";

    @Column(name = "FECHA_ALTA", nullable = false)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm")
    private LocalDateTime fechaAlta;

    @Column(name = "USUARIO_MODIFICACION", length = 50)
    private String usuarioModificacion;

    @Column(name = "FECHA_MODIFICACION")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm")
    private LocalDateTime fechaModificacion;
}
