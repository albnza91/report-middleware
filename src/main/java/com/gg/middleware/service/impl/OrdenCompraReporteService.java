package com.gg.middleware.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.gg.middleware.dto.OrdenCompraDetalleItem;
import com.gg.middleware.enums.FormatReporte;
import com.gg.middleware.persistence.entity.OrdenCompra;
import com.gg.middleware.repository.service.CobrosService;
import com.gg.middleware.repository.service.OrdenCompraService;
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
import static com.gg.middleware.utils.Utils.FECHA_FORMATO_DD_MM_YYYY_HORA;

@Service
@RequiredArgsConstructor
public class OrdenCompraReporteService implements GenerarReportService<OrdenCompra> {

    private final OrdenCompraService service;
    private final JasperService<OrdenCompraDetalleItem> jasperService;
    private final CobrosService cobrosService;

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
        var items = service.getDetalleOC(id);
        return jasperService.generarResporte(id,params, items, REPORTE_OC);
    }

    @Override
    public OrdenCompra obtenerEntityById(long id) {
        return service.getById(id);
    }

    @Override
    public Map<String, Object> cargarParametros(OrdenCompra entity) {
        Map<String, Object> params = new HashMap<>();
        params.put("LOGO_IMAGEN",getImage());
        params.put("numeroOC",entity.getId().toString());
        params.put("fechaEmision",Optional.ofNullable(entity.getFechaOrdenCompra())
                .map(f->f.format(FECHA_FORMATO_DD_MM_YYYY_HORA.getDateTimeFormatter()))
                .orElse(""));
        params.put("ESTADO",entity.getEstado());
        params.put("proveedorNombre",entity.getProveedor().getNombreComercial());
        params.put("proveedorRuc",entity.getProveedor().getPersona().getDoc());
        params.put("proveedorDireccion",entity.getProveedor().getPersona().getDireccion());
        params.put("proveedorContacto",entity.getProveedor().getPersona().getCelular());
        params.put("lugarEntrega","");
        params.put("direccionEntrega","");
        params.put("observaciones","");
        params.put("totalLetras",convertir(entity.getTotalCompra()));
        params.put("USUARIO_ALTA",entity.getUsuarioAlta());
        params.put("FECHA_ALTA",Optional.ofNullable(entity.getFechaAlta())
                .map(f->f.format(FECHA_FORMATO_DD_MM_YYYY_HORA.getDateTimeFormatter()))
                .orElse(""));
        params.put("USUARIO_MODIFICACION",entity.getUsuarioModificacion());
        return params;
    }
}