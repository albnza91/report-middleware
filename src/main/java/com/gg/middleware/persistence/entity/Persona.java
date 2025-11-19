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
@Table(name = "TBL_PERSONAS", schema = "USR")
@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
public class Persona {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "PRIMER_NOMBRE", nullable = false, length = 255)
    private String primerNombre;

    @Column(name = "SEGUNDO_NOMBRE", length = 255)
    private String segundoNombre;

    @Column(name = "PRIMER_APELLIDO", nullable = false, length = 255)
    private String primerApellido;

    @Column(name = "SEGUNDO_APELLIDO", length = 255)
    private String segundoApellido;

    @Column(name = "CI", nullable = false, length = 50)
    private String ci;

    @Column(name = "RUC", length = 50)
    private String ruc;

    @Column(name = "DIGITO_VERIFICADOR", length = 1)
    private String digitoVerificador;

    @Column(name = "DIRECCION", length = 255)
    private String direccion;

    @Column(name = "CELULAR", length = 20)
    private String celular;

    @Column(name = "EMAIL", nullable = false, length = 255)
    private String email;

    @Column(name = "ESTADO", nullable = false, length = 1)
    private String estado;

    @Column(name = "USUARIO_ALTA", nullable = false, length = 50)
    private String usuarioAlta;

    @Column(name = "FECHA_ALTA", nullable = false)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm")
    private LocalDateTime fechaAlta;

    @Column(name = "USUARIO_MODIFICACION", length = 50)
    private String usuarioModificacion;

    @Column(name = "FECHA_MODIFICACION")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm")
    private LocalDateTime fechaModificacion;

    public String getInfo(){
        return String.format("%s %s",this.getPrimerNombre(),this.getPrimerApellido());
    }

    public String getDoc(){
        return this.ruc != null ? this.ruc : this.ci;
    }
}
