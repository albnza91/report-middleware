package com.gg.middleware.service.impl;

import com.gg.middleware.dto.Item;
import com.gg.middleware.service.JasperService;
import lombok.RequiredArgsConstructor;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.util.JRLoader;
import org.springframework.stereotype.Service;

import java.io.*;
import java.util.*;

@Service
@RequiredArgsConstructor
public class JasperServiceImpl<T> implements JasperService<T> {

    @Override
    public byte[] generarResporte(Long id, Map<String, Object> params, List<T> items, String jasperPath)
            throws JRException, IOException {

        File file = new File(jasperPath);


        // Cargar el .jasper precompilado en vez de compilar el jrxml
        try (InputStream jasperStream = new FileInputStream(file)) {

            JasperReport jasperReport = (JasperReport) JRLoader.loadObject(jasperStream);

            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(items);
            JasperPrint print = JasperFillManager.fillReport(jasperReport, params, dataSource);

            return JasperExportManager.exportReportToPdf(print);
        }
    }

    @Override
    public byte[] generarResporte(Long id, Map<String, Object> params, String jasperPath) throws JRException, IOException {
        File file = new File(jasperPath);


        // Cargar el .jasper precompilado en vez de compilar el jrxml
        try (InputStream jasperStream = new FileInputStream(file)) {

            JasperReport jasperReport = (JasperReport) JRLoader.loadObject(jasperStream);

            JasperPrint print = JasperFillManager.fillReport(jasperReport, params);

            return JasperExportManager.exportReportToPdf(print);
        }
    }

}
