package com.ms.msbom.infrastructure.mappers;

import com.ms.msbom.application.dto.product.in.ProductRequest;
import com.ms.msbom.application.dto.product.out.ProductResponse;
import com.ms.msbom.domain.models.ProductModel;
import com.ms.msbom.infrastructure.repository.entity.Product;

public class ProductMapper {

    public static ProductModel toModel(ProductRequest request){
        return new ProductModel(
                null,
                request.name()
        );
    }

    public static Product toEntity(ProductModel model){

        Product product = new Product();
        product.setName(model.name());

        return product;
    }

    public static ProductModel toModel(Product entity){
        return new ProductModel(
                entity.getId(),
                entity.getName()
        );
    }

    public static ProductResponse toResponse(ProductModel model){
        return new ProductResponse(
                model.id(),
                model.name()
        );
    }
}
