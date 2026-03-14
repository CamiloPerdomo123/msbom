package com.ms.msbom.application.port.interactor;

import com.ms.msbom.application.dto.materials.in.MaterialRequest;
import com.ms.msbom.application.dto.materials.out.MaterialResponse;
import reactor.core.publisher.Mono;

public interface IMaterialService {
    Mono<MaterialResponse>create(MaterialRequest materialRequest, Long productId);
}
