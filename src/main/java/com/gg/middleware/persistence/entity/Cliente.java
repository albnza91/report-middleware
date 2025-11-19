package com.gg.middleware.persistence.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
@Table(name = "TBL_CLIENTES", schema = "USR")
@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "ID_PERSONA", nullable = false)
    private Persona persona;

    @Column(name = "NOMBRE_COMERCIAL", length = 255)
    private String nombreComercial;

    @Column(name = "TIPO", nullable = false, length = 1)
    private String tipo = "F"; // F por defecto (ej: Física o Jurídica)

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


}
