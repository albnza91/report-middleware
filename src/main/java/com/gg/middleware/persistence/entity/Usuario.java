package com.gg.middleware.persistence.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@NoArgsConstructor
@Data
@Entity
@Table(name = "TBL_USUARIOS", schema = "USR")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "PASSWORD_SALT", nullable = false, length = 255)
    private String passwordSalt;

    @JoinColumn(name = "ID_PERSONA", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY)
    private Persona persona;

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

    public String getInfo(){
        return this.getPersona().getPrimerNombre() + " " + this.persona.getPrimerApellido();
    }
}