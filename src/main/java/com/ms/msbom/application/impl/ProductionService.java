package com.ms.msbom.application.impl;

import com.ms.msbom.application.dto.production.out.MaterialRequirement;
import com.ms.msbom.application.dto.production.out.ProductionResponse;
import com.ms.msbom.application.port.interactor.IProductionService;
import com.ms.msbom.infrastructure.mappers.MaterialMapper;
import com.ms.msbom.infrastructure.mappers.ProductMapper;
import com.ms.msbom.infrastructure.repository.persistence.MaterialRepository;
import com.ms.msbom.infrastructure.repository.persistence.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class ProductionService implements IProductionService {

    private final ProductRepository productRepository;
    private final MaterialRepository materialRepository;

    public Mono<ProductionResponse> calculate(Long productId, Integer quantity){

        return productRepository.findById(productId)
                .map(ProductMapper::toModel)

                .flatMap(product ->
                        materialRepository.findByProductId(productId)
                                .map(MaterialMapper::toModel)

                                .map(material -> new MaterialRequirement(
                                        material.material(),
                                        material.calculateRequired(quantity)
                                ))

                                .collectList()

                                .map(materials -> new ProductionResponse(
                                        product.name(),
                                        quantity,
                                        materials
                                ))
                );
    }
}
