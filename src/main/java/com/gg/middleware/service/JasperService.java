package com.gg.middleware.service;

import net.sf.jasperreports.engine.JRException;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public interface JasperService<T> {

    byte[] generarResporte(Long id, Map<String, Object> params, List<T> items, String jasperPath)
            throws JRException, IOException;

    byte[] generarResporte(Long id, Map<String, Object> params, String jasperPath)
            throws JRException, IOException;
}
