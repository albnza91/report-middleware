package com.gg.middleware.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.gg.middleware.service.GenerateXMLService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GenerateXMLServiceImpl<T> implements GenerateXMLService<T> {

    private final XmlMapper xmlMapper;

    @Override
    public byte[] generarXML(T entity) throws JsonProcessingException {
        // Habilita la indentación para que el XML sea legible
        xmlMapper.enable(com.fasterxml.jackson.databind.SerializationFeature.INDENT_OUTPUT);

        String xmlString = xmlMapper.writeValueAsString(entity);
        return xmlString.getBytes();
    }
}
