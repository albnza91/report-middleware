package com.gg.middleware.utils;

import com.gg.middleware.persistence.entity.Factura;
import com.gg.middleware.exception.MiddlewareException;
import com.ibm.icu.text.RuleBasedNumberFormat;
import com.ibm.icu.util.ULocale;
import lombok.extern.slf4j.Slf4j;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

import static com.gg.middleware.utils.UtilNumberFormat.formatFactura;

@Slf4j
public class Utils {

    public static final DateTimeFormatterUtil FECHA_FORMATO_DD_MM_YYYY = new DateTimeFormatterUtil("dd-MM-yyyy");
    public static final DateTimeFormatterUtil FECHA_FORMATO_DD_MM_YYYY_HORA = new DateTimeFormatterUtil("dd-MM-yyyy HH:mm:ss");
    public static final String REPORTE_FACTURA = "reporte/factura_con_logo.jasper";
    public static final String REPORTE_FACTURA_V2 = "reporte/FAC_NDC_reporte.jasper";
    public static final String REPORTE_PRESUPUESTO = "reporte/presupuesto-report.jasper";
    public static final String REPORTE_RECIBO = "reporte/recibo_reporte.jasper";
    public static final String REPORTE_INVENTARIO = "reporte/inventario_reporte.jasper";
    public static final String REPORTE_HABILITACION_CAJA = "reporte/apertura_caja_reporte.jasper";
    public static final String REPORTE_CIERRE_CAJA = "reporte/cierre_caja_reporte.jasper";
    public static final String REPORTE_OT = "reporte/ot_reporte.jasper";
    public static final String REPORTE_OC = "reporte/oc_reporte.jasper";
    public static final String PREFIX_NUMERO_LETRA = "GUARANIES ";
    public static final String LANG_TAG = "es";
    public static final String SIN_ESPECIFICAR = "N/A";
    public static final long IVA_5 = 5;
    public static final long IVA_10 = 10;

    private static final ThreadLocal<RuleBasedNumberFormat> formatter =
            ThreadLocal.withInitial(() -> {
                // Usamos ULocale en lugar de Locale cuando trabajamos con ICU
                ULocale uLocale = new ULocale(LANG_TAG);
                return new RuleBasedNumberFormat(uLocale, RuleBasedNumberFormat.SPELLOUT);
            });

    public static BufferedImage getImage(){
        InputStream logoStream = Utils.class.getResourceAsStream("/img/gg-factura-logo.png");
        try {
            return ImageIO.read(logoStream);
        } catch (IOException e) {
            log.info("error al obtener imagen: {}",e.getMessage(),e);
            throw new MiddlewareException(e.getMessage());
        }
    }

    public static String convertir(Number numero) {
        if (numero == null)
            return "";

        var infinitoCheck = controlInfinito(numero);
        if(infinitoCheck != null)
            return infinitoCheck;

        var stringNumero = numero.toString();
        if(stringNumero.contains("E") || stringNumero.contains("e")) {
            log.info("El número {} está en notación científica, no se puede convertir a texto.", stringNumero);
            return stringNumero;
        }

        return conversionBigDecimal(numero);
    }

    public static String crearNumeroFactura(Factura factura){
        return factura.getTalonario()
                .getPuntoExpedicion()
                .concat("-")
                .concat(formatFactura(factura.getNroFactura()));
    }

    private static String controlInfinito(Number numero){
        if (numero instanceof Double && !Double.isFinite((Double) numero)) {
            log.warn("Número no finito (Infinito o NaN) no se puede convertir.");
            return numero.toString(); // Retorna "Infinity" o "NaN"
        }
        if (numero instanceof Float && !Float.isFinite((Float) numero)) {
            log.warn("Número no finito (Infinito o NaN) no se puede convertir.");
            return numero.toString();
        }
        return null;
    }

    private static String conversionBigDecimal(Number numero){
        BigDecimal numeroBd;
        try {
            if (numero instanceof BigDecimal)
                numeroBd = (BigDecimal) numero;
            else
                numeroBd = new BigDecimal(numero.toString());
        } catch (NumberFormatException e) {
            log.error("Error al convertir Number a BigDecimal: {}", numero, e);
            return ""; // Devuelve el número original si falla
        }

        // Obtenemos la parte entera (ej. 150.25 -> 150)
        BigDecimal parteEntera = numeroBd.setScale(0, RoundingMode.DOWN);

        // Obtenemos la parte decimal (ej. 150.25 -> 0.25)
        BigDecimal parteDecimal = numeroBd.subtract(parteEntera).abs();

        // Convertimos la parte decimal a "centavos" (ej. 0.25 -> 25, 0.5 -> 50, 0.05 -> 5)
        // Multiplicamos por 100 y redondeamos al centavo más cercano.
        long centavos = parteDecimal.multiply(new BigDecimal(100))
                .setScale(0, RoundingMode.HALF_UP) // Redondeo estándar
                .longValue();

        // Formateamos la parte entera
        String textoParteEntera = PREFIX_NUMERO_LETRA.concat(formatter.get().format(parteEntera));

        if (centavos == 0)
            return textoParteEntera;
        else
            return String.format("%s con %s centavos",textoParteEntera,formatter.get().format(centavos));
    }

    public static LocalDate stringToLocalDate(String fecha){
        try {
            return LocalDate.parse(fecha,FECHA_FORMATO_DD_MM_YYYY.getDateTimeFormatter());
        }catch (Exception e){
            log.error("error en parseo de fecha",e);
            System.out.println(FECHA_FORMATO_DD_MM_YYYY.getPartter());
            throw new MiddlewareException("Formato de fecha invalido, debe ser "+FECHA_FORMATO_DD_MM_YYYY.getPartter());
        }

    }
}
