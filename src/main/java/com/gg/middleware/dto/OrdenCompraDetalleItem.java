package com.gg.middleware.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static com.gg.middleware.utils.Utils.FECHA_FORMATO_DD_MM_YYYY_HORA;

@Data
@NoArgsConstructor
public class OrdenCompraDetalleItem {
    private String codigo;
    private String descripcion;
    private Integer cantidad;
    private String usuarioAlta;
    private String fechaAlta;
    private String usuarioModificacion;
    private String fechaModificacion;
    private BigDecimal precioUnitario; // Costo
    private BigDecimal subtotal;

    public OrdenCompraDetalleItem(long idArticulo, String nombreArticulo,Integer cantidad, String usuarioAlta,
                                  LocalDateTime fechaAlta, String usuarioModificacion, LocalDateTime fechaModificacion) {
        this.codigo = String.valueOf(idArticulo);
        this.descripcion = nombreArticulo;
        this.cantidad = cantidad;
        this.usuarioAlta = usuarioAlta;
        this.fechaAlta = Optional.ofNullable(fechaAlta)
                .map(f->f.format(FECHA_FORMATO_DD_MM_YYYY_HORA.getDateTimeFormatter()))
                .orElse("");
        this.usuarioModificacion = usuarioModificacion;
        this.fechaModificacion = Optional.ofNullable(fechaModificacion)
                .map(f->f.format(FECHA_FORMATO_DD_MM_YYYY_HORA.getDateTimeFormatter()))
                .orElse("");
    }

    public OrdenCompraDetalleItem(long idArticulo, String nombreArticulo,Integer cantidad,BigDecimal precioUnitario,
                                  BigDecimal subtotal) {
        this.codigo = String.valueOf(idArticulo);
        this.descripcion = nombreArticulo;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.subtotal = subtotal;
    }
}