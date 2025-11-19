package com.gg.middleware.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.gg.middleware.dto.CierreCajaItem;
import com.gg.middleware.enums.FormatReporte;
import com.gg.middleware.persistence.entity.HabilitacionCaja;
import com.gg.middleware.persistence.entity.Usuario;
import com.gg.middleware.repository.service.CierreCajaService;
import com.gg.middleware.repository.service.HabilitacionCajaService;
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
public class CierreCajaReporteService implements GenerarReportService<HabilitacionCaja> {

    private final HabilitacionCajaService habilitacionCajaService;
    private final CierreCajaService cierreCajaService;
    private final JasperService<CierreCajaItem> jasperService;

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
        var itemCierre = cierreCajaService.getCierreByHabilitacion(entity.getId());
        return jasperService.generarResporte(id,params,itemCierre, REPORTE_CIERRE_CAJA);
    }

    @Override
    public HabilitacionCaja obtenerEntityById(long id) {
        return habilitacionCajaService.getById(id);
    }

    @Override
    public Map<String, Object> cargarParametros(HabilitacionCaja entity) {
        Map<String, Object> params = new HashMap<>();
        params.put("LOGO_IMAGEN",getImage());
        params.putAll(cargarHabilitacion(entity));
        return params;
    }

    Map<String, Object> cargarHabilitacion(HabilitacionCaja entity){
        Map<String, Object> params = new HashMap<>();
        params.put("ID_HABILITACION",entity.getId().toString());
        params.put("ESTADO",entity.getEstado());
        params.put("ID_USUARIO_CAJERO",this.cajero(entity.getUsuario()));
        params.put("FEC_HABILITACION",Optional.ofNullable(entity.getFechaHabilitacion())
                .map(f -> f.format(FECHA_FORMATO_DD_MM_YYYY_HORA.getDateTimeFormatter()))
                .orElse(""));
        params.put("FEC_CIERRE", Optional.ofNullable(entity.getFechaCierre())
                                .map(f -> f.format(FECHA_FORMATO_DD_MM_YYYY_HORA.getDateTimeFormatter()))
                                .orElse(""));
        params.put("SALDO_INICIAL",entity.getSaldoInicial());
        return params;
    }

    private String cajero(Usuario user){
        var persona = user.getPersona();
        return String.format("(%d) %s %s",
                user.getId(),
                Optional.ofNullable(persona.getPrimerNombre()).orElse(""),
                Optional.ofNullable(persona.getPrimerApellido()).orElse(""));
    }
}
