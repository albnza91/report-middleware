package com.gg.middleware.dto;

import com.gg.middleware.persistence.entity.CierreCaja;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static com.gg.middleware.utils.Utils.FECHA_FORMATO_DD_MM_YYYY_HORA;

@Data
@NoArgsConstructor
public class CierreCajaItem {

    private String idItem;
    private String idFormaPago;
    private BigDecimal monto;
    private String estado;
    private String usuarioAlta;
    private String fechaAlta; // Asumiendo que ya lo pasas como String formateado
    private String usuarioModificacion;
    private String fechaModificacion;

    public CierreCajaItem(CierreCaja entity){
        System.out.println(entity.toString());
        this.idItem = entity.getId().getIdItem().toString();
        this.idFormaPago = entity.getFormaPago().getFormaPago();
        this.monto = entity.getMonto();
        this.estado = String.valueOf(entity.getEstado());
        this.usuarioAlta = entity.getUsuarioAlta();
        this.fechaAlta = Optional.ofNullable(entity.getFechaAlta())
                .map(f->f.format(FECHA_FORMATO_DD_MM_YYYY_HORA.getDateTimeFormatter()))
                .orElse("");
        this.usuarioModificacion = Optional.ofNullable(entity.getUsuarioModificacion()).orElse("");
        this.fechaModificacion = Optional.ofNullable(entity.getFechaModificacion())
                .map(f->f.format(FECHA_FORMATO_DD_MM_YYYY_HORA.getDateTimeFormatter()))
                .orElse("");

    }

}
