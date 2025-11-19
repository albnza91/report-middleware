package com.gg.middleware.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import net.sf.jasperreports.engine.JRException;

import java.io.IOException;
import java.util.Map;

public interface GenerarReportService<T> {
    byte[] generarReportePorFormat(long id, String format) throws JRException, IOException;
    byte[] generarXML(long id) throws JsonProcessingException;
    byte[] generarReportePDF(long id) throws JRException, IOException;
    T obtenerEntityById(long id);
    Map<String, Object> cargarParametros(T entity);
}
