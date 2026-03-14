package com.ms.msbom.infrastructure.mappers;

import com.ms.msbom.application.dto.production.out.MaterialRequirement;
import com.ms.msbom.domain.models.MaterialModel;

public class ProductionMapper {

    public static MaterialRequirement toRequirement(
            MaterialModel material,
            Integer productionQuantity){

        return new MaterialRequirement(
                material.material(),
                material.calculateRequired(productionQuantity)
        );
    }
}
