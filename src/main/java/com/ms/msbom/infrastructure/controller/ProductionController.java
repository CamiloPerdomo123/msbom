package com.ms.msbom.infrastructure.controller;

import com.ms.msbom.application.dto.production.out.ProductionResponse;
import com.ms.msbom.application.port.input.IProductionController;
import com.ms.msbom.application.port.interactor.ILogging;
import com.ms.msbom.application.port.interactor.IProductionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.time.Instant;

@RestController
@RequestMapping("/production")
@RequiredArgsConstructor
public class ProductionController implements IProductionController {


    private final IProductionService productionService;
    private final ILogging logging;

    @Override
    @GetMapping("/calculate")
    public Mono<ResponseEntity<ProductionResponse>> calculate(@RequestParam Long productId, @RequestParam Integer quantity) {

        Instant inicio = Instant.now();

        logging.info("INICIO | Class: {} | Method: calculate | productId: {} | quantity: {}",
                this.getClass().getSimpleName(),
                productId,
                quantity);

        return productionService.calculate(productId, quantity)

                .map(response -> ResponseEntity
                        .status(HttpStatus.OK)
                        .body(response))

                .doOnSuccess(response -> {
                    Duration duracion = Duration.between(inicio, Instant.now());

                    logging.info("FIN | Class: {} | Method: calculate | tiempo respuesta: {} ms | response: {}",
                            this.getClass().getSimpleName(),
                            duracion.toMillis(),
                            response.getBody());
                });
    }
}
