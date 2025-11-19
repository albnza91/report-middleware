package com.gg.middleware.persistence.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Representa la tabla TBL_FACTURAS de la base de datos.
 */
@NoArgsConstructor
@Data
@Entity
@Table(name = "TBL_FACTURAS", schema = "USR",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"ID_TALONARIO", "NRO_FACTURA"}, name = "UK_FACTURAS")
        })
@JacksonXmlRootElement(localName = "factura")
public class Factura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    // --- Relaciones (Foreign Keys) ---

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_CLIENTE", nullable = false)
    private Cliente cliente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_PRESUPUESTO")
    private Presupuesto presupuesto;


    @JoinColumn(name = "ID_FACTURA")
    @OneToOne(fetch = FetchType.LAZY)
    @JsonManagedReference
    private Factura facturaReferencia;

    // --- Columnas de la tabla ---

    @Column(name = "NRO_FACTURA", nullable = false)
    private Integer nroFactura;

    @Column(name = "FECHA", nullable = false)
    private LocalDate fecha;

    @Column(name = "CONDICION", length = 2, nullable = false)
    private String condicion;

    @Column(name = "TOTAL_EXENTA", precision = 11, scale = 2, nullable = false)
    private BigDecimal totalExenta;

    @Column(name = "TOTAL_GRAVADA", precision = 11, scale = 2, nullable = false)
    private BigDecimal totalGravada;

    @Column(name = "TOTAL_IVA", precision = 11, scale = 2, nullable = false)
    private BigDecimal totalIva;

    @Column(name = "TOTAL_FACTURA", precision = 11, scale = 2, nullable = false)
    private BigDecimal totalFactura;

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

    @JoinColumn(name = "ID_TALONARIO")
    @ManyToOne(fetch = FetchType.LAZY)
    private Talonario talonario;

    @JacksonXmlElementWrapper(localName = "items") // Envuelve la lista en un tag <items>
    @JacksonXmlProperty(localName = "item")
    @OneToMany(mappedBy = "factura", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<FacturaDetalle> detalles = new ArrayList<>();



}
