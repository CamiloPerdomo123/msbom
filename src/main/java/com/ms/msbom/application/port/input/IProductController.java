package com.ms.msbom.application.port.input;

import com.ms.msbom.application.dto.product.in.ProductRequest;
import com.ms.msbom.application.dto.product.out.ProductResponse;
import org.springframework.http.ResponseEntity;
import reactor.core.publisher.Mono;

public interface IProductController {

    Mono<ResponseEntity<ProductResponse>> create(ProductRequest request);
}
