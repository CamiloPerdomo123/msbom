package com.ms.msbom.infrastructure.mappers;

import com.ms.msbom.application.dto.materials.in.MaterialRequest;
import com.ms.msbom.domain.models.MaterialModel;
import com.ms.msbom.infrastructure.repository.entity.Material;

public class MaterialMapper {

    public static MaterialModel toModel(MaterialRequest request, Long productId) {
        return new MaterialModel(
                null,
                request.material(),
                request.quantity(),
                productId
        );
    }

    public static Material toEntity(MaterialModel model) {

        Material material = new Material();
        material.setMaterial(model.material());
        material.setQuantity(model.quantity());
        material.setProductId(model.productId());

        return material;
    }

    public static MaterialModel toModel(Material entity){
        return new MaterialModel(
                entity.getId(),
                entity.getMaterial(),
                entity.getQuantity(),
                entity.getProductId()
        );
    }
}
