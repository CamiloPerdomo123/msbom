package com.ms.msbom.application.port.interactor;

import com.ms.msbom.application.dto.product.in.ProductRequest;
import com.ms.msbom.application.dto.product.out.ProductResponse;
import reactor.core.publisher.Mono;

public interface IProductService {

    Mono<ProductResponse> createProduct(ProductRequest request);

}
