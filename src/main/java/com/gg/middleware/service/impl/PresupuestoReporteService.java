package com.gg.middleware.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.gg.middleware.dto.Item;
import com.gg.middleware.persistence.entity.Presupuesto;
import com.gg.middleware.persistence.entity.PresupuestoDetalle;
import com.gg.middleware.enums.FormatReporte;
import com.gg.middleware.repository.service.PresupuestoService;
import com.gg.middleware.service.GenerarReportService;
import com.gg.middleware.service.GenerateXMLService;
import com.gg.middleware.service.JasperService;
import lombok.RequiredArgsConstructor;
import net.sf.jasperreports.engine.JRException;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.math.BigDecimal;
import java.rmi.RemoteException;
import java.util.*;

import static com.gg.middleware.enums.ItemsState.D;
import static com.gg.middleware.utils.Utils.*;

@Service
@RequiredArgsConstructor
public class PresupuestoReporteService implements GenerarReportService<Presupuesto> {

    private final PresupuestoService service;
    private final JasperService<Item> jasperService;
    private final GenerateXMLService<Presupuesto> generateXMLService;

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
        return generateXMLService.generarXML(obtenerEntityById(id));
    }

    @Override
    public byte[] generarReportePDF(long id) throws JRException, IOException {
        Presupuesto presupuesto = obtenerEntityById(id);
        Map<String,Object> params = cargarParametros(presupuesto);
        List<Item> items = cargarDetalle(presupuesto.getDetalles());
        return jasperService.generarResporte(id,params, items, REPORTE_PRESUPUESTO);
    }

    @Override
    public Presupuesto obtenerEntityById(long id) {
        return service.getPresupuestoById(id);
    }

    @Override
    public Map<String, Object> cargarParametros(Presupuesto presupuesto){
        Map<String, Object> params = new HashMap<>();
        params.put("LOGO_IMAGEN",getImage());
        params.put("rucEmisor", "80012345-6");
        params.put("razonSocialEmisor", "Garage Guru S.A.");
        params.put("timbrado", "12345678");
        params.put("numeroPresupuesto", presupuesto.getId().toString());
        params.put("validezPresupuesto", presupuesto.getValidoHasta().format(FECHA_FORMATO_DD_MM_YYYY.getDateTimeFormatter()));
        params.put("fechaEmision", presupuesto.getFechaAlta().format(FECHA_FORMATO_DD_MM_YYYY.getDateTimeFormatter()));
        params.put("rucCliente", Optional.ofNullable(presupuesto.getCliente().getPersona().getRuc()).orElse(presupuesto.getCliente().getPersona().getCi()));
        params.put("nombreCliente", presupuesto.getCliente().getPersona().getPrimerNombre() + " " +
                presupuesto.getCliente().getPersona().getPrimerApellido());
        params.put("totalGeneral", presupuesto.getTotal().doubleValue());
        params.put("totalLetras", convertir(presupuesto.getTotal().longValue()).toUpperCase(Locale.ROOT));

        return params;
    }

    private List<Item> cargarDetalle(List<PresupuestoDetalle> detalles){
        List<Item> items = new ArrayList<>();
        detalles.forEach(detalle -> {
            if (!detalle.getEstado().equalsIgnoreCase(D.name())) {
                items.add(new Item(
                        detalle.getArticulo().getDescripcion(),
                        detalle.getCantidad(),
                        // Asumiendo que getPrecio() devuelve BigDecimal
                        detalle.getPrecio(),
                        // Asumiendo que el subtotal se calcula multiplicando cantidad por precio
                        detalle.getPrecio().multiply(BigDecimal.valueOf(detalle.getCantidad()))
                ));
            }
        });
        return items;
    }
}
