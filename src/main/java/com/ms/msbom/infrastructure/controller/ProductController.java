package com.ms.msbom.infrastructure.controller;

import com.ms.msbom.application.dto.product.in.ProductRequest;
import com.ms.msbom.application.dto.product.out.ProductResponse;
import com.ms.msbom.application.port.input.IProductController;
import com.ms.msbom.application.port.interactor.ILogging;
import com.ms.msbom.application.port.interactor.IProductService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.time.Instant;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController implements IProductController {

    private final IProductService productService;
    private final ILogging logging;

    @Operation(summary = "Crear un producto")
    @Override
    @PostMapping
    public Mono<ResponseEntity<ProductResponse>> create(@RequestBody ProductRequest request) {

        Instant inicio = Instant.now();

        logging.info("INICIO | Class: {} | Method: create | productName: {}",
                this.getClass().getSimpleName(),
                request.name());

        return productService.createProduct(request)

                .map(product -> ResponseEntity
                        .status(HttpStatus.CREATED)
                        .body(product))

                .doOnSuccess(response -> {
                    Duration duracion = Duration.between(inicio, Instant.now());

                    logging.info("FIN | Class: {} | Method: create | tiempo respuesta: {} ms | product: {}",
                            this.getClass().getSimpleName(),
                            duracion.toMillis(),
                            response.getBody());
                });
    }
}
