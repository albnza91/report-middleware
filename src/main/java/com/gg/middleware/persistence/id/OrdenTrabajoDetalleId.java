package com.gg.middleware.persistence.id;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode
public class OrdenTrabajoDetalleId implements Serializable {

    @Column(name = "ID_ORDEN_TRABAJO")
    private Long idOrdenTrabajo;

    @Column(name = "ID_ITEM")
    private Integer idItem;

}
