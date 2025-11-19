package com.gg.middleware.persistence.id;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Embeddable
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode
public class CierreCajaId implements Serializable {

    @Column(name = "ID_HABILITACION_CAJA")
    private Long idHabilitacionCaja;

    @Column(name = "ID_ITEM")
    private Long idItem;
}
