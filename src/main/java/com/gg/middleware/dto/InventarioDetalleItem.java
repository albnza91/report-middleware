package com.gg.middleware.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Optional;

import static com.gg.middleware.utils.Utils.FECHA_FORMATO_DD_MM_YYYY_HORA;

@Data
@NoArgsConstructor
public class InventarioDetalleItem {
    private long idArticulo;
    private String nombreArticulo;
    private long cantidadSistema;
    private long cantidadInventario;
    private String estado;
    private String usuarioAlta;
    private String fechaAlta;
    private String usuarioModificacion;
    private String fechaModificacion;
    private long cantidadDisponible;

    public InventarioDetalleItem(long idArticulo, String nombreArticulo, long cantidadSistema,
                                 long cantidadInventario, String estado, String usuarioAlta,
                                 LocalDateTime fechaAlta, String usuarioModificacion, LocalDateTime fechaModificacion,
                                 long cantidadDisponible) {
        this.idArticulo = idArticulo;
        this.nombreArticulo = nombreArticulo;
        this.cantidadSistema = cantidadSistema;
        this.cantidadInventario = cantidadInventario;
        this.estado = estado;
        this.usuarioAlta = usuarioAlta;
        this.fechaAlta = Optional.ofNullable(fechaAlta)
                .map(f->f.format(FECHA_FORMATO_DD_MM_YYYY_HORA.getDateTimeFormatter()))
                .orElse("");
        this.usuarioModificacion = usuarioModificacion;
        this.fechaModificacion = Optional.ofNullable(fechaModificacion)
                .map(f->f.format(FECHA_FORMATO_DD_MM_YYYY_HORA.getDateTimeFormatter()))
                .orElse("");
        this.cantidadDisponible = cantidadDisponible;
    }
}
