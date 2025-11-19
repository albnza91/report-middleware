package com.gg.middleware.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.gg.middleware.dto.Item;
import com.gg.middleware.dto.OrdenTrabajoItem;
import com.gg.middleware.persistence.entity.FacturaDetalle;
import com.gg.middleware.persistence.entity.OrdenTrabajo;
import com.gg.middleware.enums.FormatReporte;
import com.gg.middleware.persistence.entity.OrdenTrabajoDetalle;
import com.gg.middleware.repository.service.OrdenTrabajoService;
import com.gg.middleware.service.GenerarReportService;
import com.gg.middleware.service.JasperService;
import lombok.RequiredArgsConstructor;
import net.sf.jasperreports.engine.JRException;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.rmi.RemoteException;
import java.util.*;

import static com.gg.middleware.enums.ItemsState.D;
import static com.gg.middleware.utils.Utils.*;

@Service
@RequiredArgsConstructor
public class OrdenTrabajoReporteService implements GenerarReportService<OrdenTrabajo> {

    private final OrdenTrabajoService service;

    private final JasperService<OrdenTrabajoItem> jasperService;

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
        OrdenTrabajo ot = obtenerEntityById(id);
        Map<String,Object> params = cargarParametros(ot);
        List<OrdenTrabajoItem> items = cargarDetalle(ot.getDetalles());
        return jasperService.generarResporte(id,params, items,REPORTE_OT);
    }

    @Override
    public OrdenTrabajo obtenerEntityById(long id) {
        return service.getOTById(id);
    }

    @Override
    public Map<String, Object> cargarParametros(OrdenTrabajo entity){
        Map<String, Object> params = new HashMap<>();
        params.put("LOGO_IMAGEN",getImage());
        params.put("ASIGNADO_A",entity.getTecnico().getInfo());
        params.put("FECHA_PROMETIDA",Optional.ofNullable(entity.getFechaModificacion())
                .map(f->f.format(FECHA_FORMATO_DD_MM_YYYY.getDateTimeFormatter()))
                .orElse(""));
        params.put("TELEFONO_CLIENTE",Optional.ofNullable(entity.getVehiculo().getCliente().getPersona().getCelular()).orElse(""));
        params.put("VEHICULO_DESCRIPCION",entity.getVehiculo().getInfo());
        params.put("VEHICULO_MATRICULA",entity.getVehiculo().getPatente());
        params.put("PROBLEMA_REPORTADO",entity.getDescripcion());
        params.put("ORDEN_TRABAJO_NRO",entity.getId().toString());
        params.put("fechaEmision",entity.getFechaAlta().format(FECHA_FORMATO_DD_MM_YYYY.getDateTimeFormatter()));
        params.put("rucCliente",entity.getVehiculo().getCliente().getPersona().getDoc());
        params.put("nombreCliente",entity.getVehiculo().getCliente().getPersona().getInfo());
        params.put("RUC_EMISOR","8009382-5");

        return params;
    }

    private List<OrdenTrabajoItem> cargarDetalle(List<OrdenTrabajoDetalle> detalles){
        List<OrdenTrabajoItem> items = new ArrayList<>();
        detalles.forEach(detalle -> {
            if (!detalle.getEstado().equalsIgnoreCase(D.name())) {
                items.add(new OrdenTrabajoItem(detalle.getCantidad(),detalle.getArticulo().getDescripcion()));
            }
        });
        return items;
    }
}
