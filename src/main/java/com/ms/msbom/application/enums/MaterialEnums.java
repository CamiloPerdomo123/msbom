package com.ms.msbom.application.enums;

import lombok.Getter;

@Getter
public enum MaterialEnums {

    MATERIAL_SUCCESS("Materiales creados con exito"),
    ;
    private String message;

    MaterialEnums(String message) {
        this.message = message;
    }
}
