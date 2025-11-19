package com.gg.middleware.enums;

public enum EstadosCRUD {
    INSERTAR("I"),
    ELIMINAR("D"),
    ACTUALIZAR("U");

    private String codigo;

    EstadosCRUD(String codigo){
        this.codigo=codigo;
    }

    public String getCodigo(){
        return this.codigo;
    }

}
