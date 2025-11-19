package com.gg.middleware.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.gg.middleware.dto.InventarioDetalleItem;
import com.gg.middleware.enums.FormatReporte;
import com.gg.middleware.persistence.entity.Inventario;
import com.gg.middleware.repository.service.InventarioDetalleService;
import com.gg.middleware.repository.service.InventarioService;
import com.gg.middleware.service.GenerarReportService;
import com.gg.middleware.service.JasperService;
import lombok.RequiredArgsConstructor;
import net.sf.jasperreports.engine.JRException;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.rmi.RemoteException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import static com.gg.middleware.utils.Utils.*;

@Service
@RequiredArgsConstructor
public class InventarioReportService implements GenerarReportService<Inventario> {

    private final InventarioService service;
    private final InventarioDetalleService serviceDetalle;
    private final JasperService<InventarioDetalleItem> jasperService;

    @Override
    public byte[] generarReportePorFormat(long id, String format) throws JRException, IOException {
        var formatReporte = FormatReporte.getByString(format);
        if(formatReporte == null)
            throw new RemoteException("Formato no soportado: "+format+". Solo se admiten los siguientes formatos "+ Arrays.toString(FormatReporte.values()));
        switch (formatReporte){
            case PDF -> {
                return generarReportePDF(id);
            }
            case XML -> {
                return generarXML(id);
            }
            default -> throw new RuntimeException("Formato no soportado");
        }
    }

    @Override
    public byte[] generarXML(long id) throws JsonProcessingException {
        return new byte[0];
    }

    @Override
    public byte[] generarReportePDF(long id) throws JRException, IOException {
        var entity = obtenerEntityById(id);
        Map<String,Object> params = cargarParametros(entity);
        var items = serviceDetalle.getDetalleByInventarioId(id);
        return jasperService.generarResporte(id,params, items, REPORTE_INVENTARIO);
    }

    @Override
    public Inventario obtenerEntityById(long id) {
        return service.getById(id);
    }

    @Override
    public Map<String, Object> cargarParametros(Inventario entity) {
        Map<String, Object> params = new HashMap<>();
        params.put("LOGO_IMAGEN",getImage());
        params.put("ID_INVENTARIO",entity.getId().toString());
        params.put("OBSERVACION",entity.getObservacion());
        params.put("FECHA_INVENTARIO", Optional.ofNullable(entity.getFechaInventario())
                .map(f->f.format(FECHA_FORMATO_DD_MM_YYYY_HORA.getDateTimeFormatter()))
                .orElse(""));
        params.put("FECHA_CONFIRMACION",Optional.ofNullable(entity.getFechaConfirmacion())
                .map(f->f.format(FECHA_FORMATO_DD_MM_YYYY_HORA.getDateTimeFormatter()))
                .orElse(""));
        params.put("ESTADO",entity.getEstado());
        params.put("USUARIO_ALTA",entity.getUsuarioAlta());
        params.put("FECHA_ALTA",Optional.ofNullable(entity.getFechaAlta())
                .map(f->f.format(FECHA_FORMATO_DD_MM_YYYY_HORA.getDateTimeFormatter()))
                .orElse(""));
        params.put("USUARIO_MODIFICACION",entity.getUsuarioModificacion());
        return params;
    }
}
