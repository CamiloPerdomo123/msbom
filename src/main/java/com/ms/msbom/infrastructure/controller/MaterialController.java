package com.ms.msbom.infrastructure.controller;

import com.ms.msbom.application.dto.materials.in.MaterialRequest;
import com.ms.msbom.application.dto.materials.out.MaterialResponse;
import com.ms.msbom.application.port.input.IMaterialController;
import com.ms.msbom.application.port.interactor.ILogging;
import com.ms.msbom.application.port.interactor.IMaterialService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.time.Instant;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class MaterialController implements IMaterialController {

    private final IMaterialService materialService;
    private final ILogging logging;

    @Override
    @PostMapping("/{productId}/materials")
    public Mono<ResponseEntity<MaterialResponse>> create(@RequestBody MaterialRequest request, @PathVariable Long productId) {

        Instant inicio = Instant.now();

        logging.info("INICIO | Class: {} | Method: createMaterial | productId: {} | material: {}",
                this.getClass().getSimpleName(),
                productId,
                request.material());

        return materialService.create(request, productId)

                .map(response -> ResponseEntity
                        .status(HttpStatus.CREATED)
                        .body(response))

                .doOnSuccess(response -> {
                    Duration duracion = Duration.between(inicio, Instant.now());

                    logging.info("FIN | Class: {} | Method: createMaterial | tiempo respuesta: {} ms | response: {}",
                            this.getClass().getSimpleName(),
                            duracion.toMillis(),
                            response.getBody());
                });
    }
}
