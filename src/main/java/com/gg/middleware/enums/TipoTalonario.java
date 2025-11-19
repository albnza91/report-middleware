package com.gg.middleware.enums;

import lombok.Getter;

import java.util.Arrays;

@Getter
public enum TipoTalonario {
    FACTURA("FAC","FACTURA"),
    NOTA_CREDITO("NCR","NOTA DE CREDITO");

    private String codigo;
    private String tipo;

    TipoTalonario(String codigo,String tipo){
        this.codigo = codigo;
        this.tipo = tipo;
    }

    public static TipoTalonario fromCodigo(String codigo) {
        return Arrays.stream(values())
                .filter(g -> g.getCodigo().equalsIgnoreCase(codigo))
                .findFirst()
                .orElse(null);
    }
}
