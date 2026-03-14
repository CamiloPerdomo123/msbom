package com.ms.msbom.application.port.interactor;

import com.ms.msbom.application.dto.production.out.ProductionResponse;
import reactor.core.publisher.Mono;

public interface IProductionService {

    Mono<ProductionResponse> calculate(Long productId, Integer quantity);
}
