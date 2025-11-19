package com.gg.middleware.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.gg.middleware.dto.Item;
import com.gg.middleware.dto.MedioPagoItem;
import com.gg.middleware.enums.TipoTalonario;
import com.gg.middleware.persistence.entity.Factura;
import com.gg.middleware.persistence.entity.FacturaDetalle;
import com.gg.middleware.enums.CondicionFactura;
import com.gg.middleware.enums.FormatReporte;
import com.gg.middleware.repository.service.CobrosService;
import com.gg.middleware.repository.service.FacturaService;
import com.gg.middleware.service.GenerarReportService;
import com.gg.middleware.service.GenerateXMLService;
import com.gg.middleware.service.JasperService;
import lombok.RequiredArgsConstructor;
import net.sf.jasperreports.engine.JRException;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.rmi.RemoteException;
import java.util.*;
import java.util.List;

import static com.gg.middleware.enums.ItemsState.D;
import static com.gg.middleware.utils.Utils.*;

@Service
@RequiredArgsConstructor
public class FacturaReportService implements GenerarReportService<Factura> {

    private final FacturaService facturaService;

    private final JasperService<Item> jasperService;

    private final GenerateXMLService<Factura> generateXMLService;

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
        return generateXMLService.generarXML(obtenerEntityById(id));
    }

    @Override
    public byte[] generarReportePDF(long id) throws JRException, IOException {
        Factura factura = obtenerEntityById(id);
        Map<String,Object> params = cargarParametros(factura);
        List<Item> items = cargarDetalle(factura.getDetalles());
        return jasperService.generarResporte(id,params, items, REPORTE_FACTURA_V2);
    }

    @Override
    public Factura obtenerEntityById(long id) {
        return facturaService.getFacturaById(id);
    }

    @Override
    public Map<String, Object> cargarParametros(Factura factura){
        var tipoTalonario = TipoTalonario.fromCodigo(factura.getTalonario().getTipo());

        Map<String, Object> params = new HashMap<>();
        params.put("LOGO_IMAGEN",getImage());
        if(tipoTalonario.equals(TipoTalonario.NOTA_CREDITO) && factura.getFacturaReferencia() != null){
            params.put("REFERENCIA", crearNumeroFactura(factura.getFacturaReferencia()));
        }else if(tipoTalonario.equals(TipoTalonario.FACTURA)) {
            params.put("LISTA_MEDIOS_PAGO", cargarMedioPago(factura.getId()));
            params.put("condicion_venta", Optional
                    .ofNullable(CondicionFactura.fromCodigo(factura.getCondicion()))
                    .map(CondicionFactura::getDescripcion)
                    .orElse(null));
        }

        params.put("timbrado", "12345678");
        params.put("TITULO_REPORTE", TipoTalonario.fromCodigo(factura.getTalonario().getTipo()).getTipo());
        params.put("numeroFactura", crearNumeroFactura(factura));
        params.put("fechaEmision", factura.getFechaAlta().format(FECHA_FORMATO_DD_MM_YYYY.getDateTimeFormatter()));
        params.put("rucCliente", Optional.ofNullable(factura.getCliente().getPersona().getRuc())
                .orElse(factura.getCliente().getPersona().getCi()));
        params.put("nombreCliente", factura.getCliente().getPersona().getPrimerNombre() + " " +
                factura.getCliente().getPersona().getPrimerApellido());
        params.put("TOTAL_FACTURA", factura.getTotalFactura());
        params.put("SUB_TOTAL",factura.getTotalGravada().add(factura.getTotalExenta()));
        params.put("iva_10",factura.getTotalIva());
        params.put("totalLetras", convertir(factura.getTotalFactura()).toUpperCase(Locale.ROOT));

        return params;
    }

    private List<Item> cargarDetalle(List<FacturaDetalle> detalles){
        List<Item> items = new ArrayList<>();
        detalles.forEach(detalle -> {
            if (!detalle.getEstado().equalsIgnoreCase(D.name())) {
                items.add(new Item(
                        detalle.getCantidad().intValue(),
                        detalle.getArticulo().getDescripcion(),
                        detalle.getPrecioUnitario(),
                        detalle.getMontoExenta(),
                        detalle.getIva().getValor().equals(IVA_5) ? detalle.getMontoFactura() : null,
                        detalle.getIva().getValor().equals(IVA_10) ? detalle.getMontoFactura() : null,
                        detalle.getPrecioUnitario().multiply(detalle.getCantidad())
                ));
            }
        });
        return items;
    }

    private List<MedioPagoItem> cargarMedioPago(Long facturaId){
        var medioPago = new ArrayList<MedioPagoItem>();
        var cobros = cobrosService.getByFactura(facturaId);
        cobros.forEach(cobro -> {
            medioPago.add(new MedioPagoItem(cobro.getFormaPago().getFormaPago(),cobro.getMonto()));
        });
        return medioPago;
    }

}
