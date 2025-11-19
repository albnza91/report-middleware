package com.gg.middleware.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class Item {

    private String descripcion;
    private Integer cantidad;
    private BigDecimal precioUnitario;
    private BigDecimal subtotal;
    private BigDecimal excentas;
    private BigDecimal iva5;
    private BigDecimal iva10;

    // Constructor
    public Item(Integer cantidad, String descripcion, BigDecimal precioUnitario, BigDecimal excentas, BigDecimal iva5, BigDecimal iva10,BigDecimal subtotal) {
        this.cantidad = cantidad;
        this.descripcion = descripcion;
        this.precioUnitario = precioUnitario;
        this.excentas = (excentas != null) ? excentas : BigDecimal.ZERO;
        this.iva5 = (iva5 != null) ? iva5 : BigDecimal.ZERO;
        this.iva10 = (iva10 != null) ? iva10 : BigDecimal.ZERO;
        this.subtotal = subtotal;
    }

    public Item(String descripcion, Integer cantidad, BigDecimal precioUnitario, BigDecimal subtotal) {
        this.descripcion = descripcion;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.subtotal = subtotal;
    }
}
