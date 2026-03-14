package com.ms.msbom.infrastructure;

import com.ms.msbom.application.dto.product.in.ProductRequest;
import com.ms.msbom.application.dto.product.out.ProductResponse;
import com.ms.msbom.application.port.interactor.ILogging;
import com.ms.msbom.application.port.interactor.IProductService;
import com.ms.msbom.infrastructure.controller.ProductController;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductControllerTest {

    @Mock
    private IProductService productService;

    @Mock
    private ILogging logging;

    @InjectMocks
    private ProductController productController;

    private ProductRequest request;
    private ProductResponse response;

    @BeforeEach
    void setUp() {

        request = new ProductRequest("Zapato");

        response = new ProductResponse(
                1L,
                "Zapato"
        );
    }

    @Test
    void create_shouldReturnCreatedProduct_andLogExecution() {

        when(productService.createProduct(request))
                .thenReturn(Mono.just(response));

        Mono<ResponseEntity<ProductResponse>> result =
                productController.create(request);

        StepVerifier.create(result)
                .assertNext(res -> {

                    assert res.getStatusCode().value() == 201;
                    assert res.getBody().equals(response);

                })
                .verifyComplete();

        verify(productService).createProduct(request);

        verify(logging).info(
                contains("INICIO"),
                any(),
                any()
        );

        verify(logging).info(
                contains("FIN"),
                any(),
                any(),
                any()
        );
    }
}