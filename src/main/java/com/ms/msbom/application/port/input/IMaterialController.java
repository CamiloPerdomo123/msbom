package com.ms.msbom.application.port.input;

import com.ms.msbom.application.dto.materials.in.MaterialRequest;
import com.ms.msbom.application.dto.materials.out.MaterialResponse;
import org.springframework.http.ResponseEntity;
import reactor.core.publisher.Mono;

public interface IMaterialController {

    Mono<ResponseEntity<MaterialResponse>> create (MaterialRequest request, Long productId);
}
