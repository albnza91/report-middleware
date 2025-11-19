package com.gg.middleware.enums;

import java.util.Arrays;

public enum CondicionFactura {

    CONTADO("CO","Contado"),
    CREDITO("CR","Credito");

    private String codigo;
    private String descripcion;

    CondicionFactura(String codigo,String descripcion){
        this.codigo = codigo;
        this.descripcion = descripcion;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public static CondicionFactura fromCodigo(String codigo) {
        return Arrays.stream(values())
                .filter(c -> c.getCodigo().equalsIgnoreCase(codigo))
                .findFirst()
                .orElse(null);
    }
}
