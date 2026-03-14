package com.ms.msbom.application.impl;

import com.ms.msbom.application.ApplicationException;
import com.ms.msbom.application.dto.product.in.ProductRequest;
import com.ms.msbom.application.dto.product.out.ProductResponse;
import com.ms.msbom.application.enums.ErrorApplicationEnum;
import com.ms.msbom.application.port.interactor.IProductService;
import com.ms.msbom.infrastructure.mappers.ProductMapper;
import com.ms.msbom.infrastructure.repository.persistence.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class ProductService implements IProductService {

    private final ProductRepository productRepository;
    @Override
    public Mono<ProductResponse> createProduct(ProductRequest request) {

        return productRepository.existsByName(request.name())
                .flatMap(exists -> exists
                                ? Mono.error(new ApplicationException(
                                ErrorApplicationEnum.PRODUCT_EXISTS.getMensaje(),
                                ErrorApplicationEnum.PRODUCT_EXISTS.getCodigo(),
                                HttpStatus.CONFLICT
                        ))
                                : productRepository.save(ProductMapper.toEntity(ProductMapper.toModel(request)))
                )
                .map(ProductMapper::toModel)
                .map(ProductMapper::toResponse);
    }
}
