package com.gg.middleware.service;

import com.fasterxml.jackson.core.JsonProcessingException;

public interface GenerateXMLService<T> {

    byte[] generarXML(T entity) throws JsonProcessingException;
}
