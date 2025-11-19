package com.gg.middleware.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MedioPagoItem {

    private String medio;      // Ej: "Efectivo", "Tarjeta de Crédito"
    private BigDecimal monto;
}
