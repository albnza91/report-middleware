package com.gg.middleware.persistence.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
@Table(name = "TBL_VEHICULOS", schema = "USR")
@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
public class Vehiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "ID_CLIENTE", nullable = false)
    private Cliente cliente;

    @ManyToOne(optional = false)
    @JoinColumn(name = "ID_MARCA", nullable = false)
    private Marca marca;

    @ManyToOne(optional = false)
    @JoinColumn(name = "ID_MODELO", nullable = false)
    private ModeloVehiculo modeloVehiculo;

    @Column(name = "ANIO", nullable = false, length = 255)
    private String anio;

    @Column(name = "PATENTE", nullable = false, length = 255)
    private String patente;

    @Column(name = "VIN", length = 255)
    private String vin;

    @Column(name = "NRO_MOTOR", length = 255)
    private String nroMotor;

    @Column(name = "NRO_CHASIS", length = 255)
    private String nroChasis;

    @Column(name = "COLOR", nullable = false, length = 255)
    private String color;

    @Column(name = "KILOMETRAJE", nullable = false, length = 255)
    private String kilometraje;

    @Column(name = "ULTIMA_REVISION")
    private LocalDate ultimaRevision;

    @Column(name = "COMENTARIOS", length = 4000)
    private String comentarios;

    @Column(name = "ESTADO", nullable = false, length = 1)
    private String estado = "A";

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

    public String getInfo(){
        return String.format("%s - %s - %s",this.marca.getMarca(),this.modeloVehiculo.getModelo(),this.anio);
    }
}
