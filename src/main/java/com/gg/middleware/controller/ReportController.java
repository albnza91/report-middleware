package com.gg.middleware.controller;

import com.gg.middleware.enums.FormatReporte;
import com.gg.middleware.repository.service.HabilitacionCajaService;
import com.gg.middleware.repository.service.ReciboService;
import com.gg.middleware.service.impl.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/reporte")
@RequiredArgsConstructor
@Tag(name = "Reportes en PDF", description = "API para impresion de reportes")
public class ReportController {

    private final FacturaReportService facturaReportService;
    private final PresupuestoReporteService presupuestoReporteService;
    private final ReciboReporteService reciboReporteService;
    private final InventarioReportService inventarioReportService;
    private final HabilitacionCajaReporteService habilitacionCajaReporteService;
    private final CierreCajaReporteService cierreCajaReporteService;
    private final OrdenTrabajoReporteService ordenTrabajoReporteService;
    private final OrdenCompraReporteService ordenCompraReporteService;

    @Operation(summary = "Genera el presupuesto en PDF")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "PDF generado correctamente",
                    content = @Content(
                            mediaType = "application/pdf",
                            schema = @Schema(type = "string", format = "binary")
                    )
            ),
            @ApiResponse(responseCode = "404", description = "No se encontró el presupuesto")
    })
    @GetMapping(value = "/presupuesto/{id}",produces = {MediaType.APPLICATION_PDF_VALUE,MediaType.APPLICATION_XML_VALUE,MediaType.APPLICATION_JSON_VALUE})
    public ResponseEntity<byte[]> getPresupesto(@PathVariable Long id, @RequestParam(defaultValue = "PDF") String format) throws Exception {
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,FormatReporte.PDF.name().equalsIgnoreCase(format)
                        ? "inline; filename=presupuesto-"+id+".pdf"
                        : "attachment; filename=\"presupuesto-" + id + ".xml")
                .contentType(FormatReporte.PDF.name().equalsIgnoreCase(format)
                        ? MediaType.APPLICATION_PDF
                        : MediaType.APPLICATION_XML)
                .body(presupuestoReporteService.generarReportePorFormat(id,format));
    }

    @Operation(summary = "Genera la factura en PDF")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "PDF generado correctamente",
                    content = @Content(
                            mediaType = "application/pdf",
                            schema = @Schema(type = "string", format = "binary")
                    )
            ),
            @ApiResponse(responseCode = "404", description = "No se encontró la factura")
    })
    @GetMapping(value = "/factura/{id}",produces = {MediaType.APPLICATION_PDF_VALUE,MediaType.APPLICATION_XML_VALUE,MediaType.APPLICATION_JSON_VALUE})
    public ResponseEntity<byte[]> getFactura(@PathVariable Long id,@RequestParam(defaultValue = "PDF") String format) throws Exception {

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, FormatReporte.PDF.name().equalsIgnoreCase(format)
                        ? "inline; filename=factura-"+id+".pdf"
                        :"attachment; filename=\"factura-" + id + ".xml")
                .contentType(FormatReporte.PDF.name().equalsIgnoreCase(format)
                        ? MediaType.APPLICATION_PDF
                        : MediaType.APPLICATION_XML)
                .body(facturaReportService.generarReportePorFormat(id,format));
    }

    @Operation(summary = "Genera el recibo de cofirmacion de compra en PDF")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "PDF generado correctamente",
                    content = @Content(
                            mediaType = "application/pdf",
                            schema = @Schema(type = "string", format = "binary")
                    )
            ),
            @ApiResponse(responseCode = "404", description = "No se encontró el recibo")
    })
    @GetMapping(value = "/recibo/{nroRecibo}",produces = {MediaType.APPLICATION_PDF_VALUE,MediaType.APPLICATION_JSON_VALUE})
    public ResponseEntity<byte[]> getRecibo(@PathVariable Long nroRecibo) throws Exception {

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "inline; filename=recibo-"+nroRecibo+".pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(reciboReporteService.generarReportePorFormat(nroRecibo,"PDF"));
    }

    @Operation(summary = "Genera el inventario en PDF")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "PDF generado correctamente",
                    content = @Content(
                            mediaType = "application/pdf",
                            schema = @Schema(type = "string", format = "binary")
                    )
            ),
            @ApiResponse(responseCode = "404", description = "No se encontró el inventario")
    })
    @GetMapping(value = "/inventario/{id}",produces = {MediaType.APPLICATION_PDF_VALUE,MediaType.APPLICATION_JSON_VALUE})
    public ResponseEntity<byte[]> getInventario(@PathVariable Long id) throws Exception {

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "inline; filename=inventario-"+id+".pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(inventarioReportService.generarReportePorFormat(id,"PDF"));
    }

    @Operation(summary = "Genera apertura de caja en PDF")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "PDF generado correctamente",
                    content = @Content(
                            mediaType = "application/pdf",
                            schema = @Schema(type = "string", format = "binary")
                    )
            ),
            @ApiResponse(responseCode = "404", description = "No se encontró la apertura de caja")
    })
    @GetMapping(value = "/apertura-caja/{id}",produces = {MediaType.APPLICATION_PDF_VALUE,MediaType.APPLICATION_JSON_VALUE})
    public ResponseEntity<byte[]> getAperturaCaja(@PathVariable Long id) throws Exception {

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "inline; filename=apertura-caja-"+id+".pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(habilitacionCajaReporteService.generarReportePorFormat(id,"PDF"));
    }

    @Operation(summary = "Genera el cierre de caja en PDF")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "PDF generado correctamente",
                    content = @Content(
                            mediaType = "application/pdf",
                            schema = @Schema(type = "string", format = "binary")
                    )
            ),
            @ApiResponse(responseCode = "404", description = "No se encontró el cierre de caja")
    })
    @GetMapping(value = "/cierre-caja/{id}",produces = {MediaType.APPLICATION_PDF_VALUE,MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_OCTET_STREAM_VALUE})
    public ResponseEntity<byte[]> getCierreCaja(@PathVariable Long id) throws Exception {

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "inline; filename=cierre-caja-"+id+".pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(cierreCajaReporteService.generarReportePorFormat(id,"PDF"));
    }

    @Operation(summary = "Genera el cierre de caja en PDF")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "PDF generado correctamente",
                    content = @Content(
                            mediaType = "application/pdf",
                            schema = @Schema(type = "string", format = "binary")
                    )
            ),
            @ApiResponse(responseCode = "404", description = "No se encontró el cierre de caja")
    })
    @GetMapping(value = "/ot/{id}",produces = {MediaType.APPLICATION_PDF_VALUE,MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_OCTET_STREAM_VALUE})
    public ResponseEntity<byte[]> getOT(@PathVariable Long id) throws Exception {

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "inline; filename=orden-trabajo-"+id+".pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(ordenTrabajoReporteService.generarReportePorFormat(id,"PDF"));
    }

    @Operation(summary = "Genera el cierre de caja en PDF")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "PDF generado correctamente",
                    content = @Content(
                            mediaType = "application/pdf",
                            schema = @Schema(type = "string", format = "binary")
                    )
            ),
            @ApiResponse(responseCode = "404", description = "No se encontró el cierre de caja")
    })
    @GetMapping(value = "/oc/{id}",produces = {MediaType.APPLICATION_PDF_VALUE,MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_OCTET_STREAM_VALUE})
    public ResponseEntity<byte[]> getOC(@PathVariable Long id) throws Exception {

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "inline; filename=orden-trabajo-"+id+".pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(ordenCompraReporteService.generarReportePorFormat(id,"PDF"));
    }
}
