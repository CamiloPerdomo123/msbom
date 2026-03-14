package com.ms.msbom.domain.models;

public record MaterialModel(
        Long id,
        String material,
        Integer quantity,
        Long productId
) {

    public Integer calculateRequired(Integer productionQuantity){
        return quantity * productionQuantity;
    }
}
