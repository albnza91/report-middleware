package com.gg.middleware.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.gg.middleware.persistence.entity.Recibo;
import com.gg.middleware.persistence.entity.ReciboDetalle;
import com.gg.middleware.enums.FormatReporte;
import com.gg.middleware.repository.service.ReciboService;
import com.gg.middleware.service.GenerarReportService;
import com.gg.middleware.service.JasperService;
import lombok.RequiredArgsConstructor;
import net.sf.jasperreports.engine.JRException;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.rmi.RemoteException;
import java.util.*;

import static com.gg.middleware.utils.Utils.*;
import static com.gg.middleware.utils.Utils.FECHA_FORMATO_DD_MM_YYYY;
import static com.gg.middleware.utils.Utils.convertir;

@Service
@RequiredArgsConstructor
public class ReciboReporteService implements GenerarReportService<Recibo> {

    private final ReciboService service;

    private final JasperService<Object> jasperService;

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
        Recibo recibo = obtenerEntityById(id);
        Map<String,Object> params = cargarParametros(recibo);
        return jasperService.generarResporte(id,params, REPORTE_RECIBO);
    }

    @Override
    public Recibo obtenerEntityById(long id) {
        return service.getById(id);
    }

    @Override
    public Map<String, Object> cargarParametros(Recibo recibo){
        Map<String, Object> params = new HashMap<>();
        params.put("LOGO_IMAGEN",getImage());
        params.put("rucEmisor", "80012345-6");
        params.put("numeroRecibo", recibo.getNroRecibo().toString());
        params.put("fechaPago", recibo.getFecha().format(FECHA_FORMATO_DD_MM_YYYY.getDateTimeFormatter()));
        params.put("rucCliente", Optional.ofNullable(recibo.getCliente().getPersona().getRuc()).orElse(recibo.getCliente().getPersona().getCi()));
        params.put("nombreCliente", recibo.getCliente().getPersona().getPrimerNombre() + " " +
                recibo.getCliente().getPersona().getPrimerApellido());
        params.put("totalPagado", recibo.getTotalRecibo());
        params.put("totalLetras", convertir(recibo.getTotalRecibo().longValue()).toUpperCase(Locale.ROOT));
        params.put("concepto", this.crearConcepto(recibo.getDetalles()));
        return params;
    }

    private String crearConcepto(List<ReciboDetalle> detalles) {
        StringBuilder concepto = new StringBuilder();
        concepto.append("Pago correspondiente a: ");
        detalles.forEach(detalle -> {
            concepto.append("Factura N° ").append(crearNumeroFactura(detalle.getFactura()))
                    .append(" - Monto: ").append(detalle.getMonto().toString()).append("; ");
        });
        return concepto.toString();
    }
}
