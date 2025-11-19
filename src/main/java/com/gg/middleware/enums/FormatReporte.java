package com.gg.middleware.enums;

import java.util.stream.Stream;

public enum FormatReporte {
    PDF,
    XML;

    public static FormatReporte getByString(String format){
       return Stream.of(values())
                .filter(estado -> estado.name().equalsIgnoreCase(format))
                .findFirst()
               .orElse(null);
    }
}
