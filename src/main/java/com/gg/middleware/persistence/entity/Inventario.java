package com.gg.middleware.persistence.entity;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@NoArgsConstructor
@Data
@Entity
@Table(name = "TBL_INVENTARIOS", schema = "USR")
public class Inventario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String observacion;

    private LocalDateTime fechaInventario;

    private LocalDateTime fechaConfirmacion;

    private String estado;

    private String usuarioAlta;

    private LocalDateTime fechaAlta;

    private String usuarioModificacion;

    private LocalDateTime fechaModificacion;

    private int enUso;

}