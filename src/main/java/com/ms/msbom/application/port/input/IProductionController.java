package com.ms.msbom.application.port.input;

import com.ms.msbom.application.dto.production.out.ProductionResponse;
import org.springframework.http.ResponseEntity;
import reactor.core.publisher.Mono;

public interface IProductionController {

    Mono<ResponseEntity<ProductionResponse>> calculate(Long productId, Integer quantity);
}
