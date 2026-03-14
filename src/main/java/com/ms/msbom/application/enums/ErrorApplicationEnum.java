package com.ms.msbom.application.enums;

import lombok.Getter;

@Getter
public enum ErrorApplicationEnum {
    PRODUCT_EXISTS("01","Error, El producto ya existe"),
    ;

    private final String codigo;
    private final String mensaje;

    ErrorApplicationEnum(String codigo, String mensaje) {
        this.codigo = "MSBOM - " + codigo;
        this.mensaje = mensaje;
    }
}
