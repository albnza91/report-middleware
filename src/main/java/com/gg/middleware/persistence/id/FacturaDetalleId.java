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
public class FacturaDetalleId implements Serializable {

    @Column(name = "ID_FACTURA")
    private Long idFactura;

    @Column(name = "ID_ITEM")
    private Integer idItem;
}
