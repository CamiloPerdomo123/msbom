package com.ms.msbom.infrastructure;

import com.ms.msbom.application.dto.production.out.MaterialRequirement;
import com.ms.msbom.application.dto.production.out.ProductionResponse;
import com.ms.msbom.application.port.interactor.ILogging;
import com.ms.msbom.application.port.interactor.IProductionService;
import com.ms.msbom.infrastructure.controller.ProductionController;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;


import java.util.List;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductionControllerTest {

    @Mock
    private IProductionService productionService;

    @Mock
    private ILogging logging;

    @InjectMocks
    private ProductionController productionController;

    private ProductionResponse response;

    @BeforeEach
    void setUp() {

        List<MaterialRequirement> materials = List.of(
                new MaterialRequirement("Cuero", 200),
                new MaterialRequirement("Suela", 100)
        );

        response = new ProductionResponse(
                "Zapato",
                2,
                materials
        );
    }

    @Test
    void calculate_shouldReturnProductionResponse_andLogExecution() {

        Long productId = 1L;
        Integer quantity = 10;

        when(productionService.calculate(productId, quantity))
                .thenReturn(Mono.just(response));

        Mono<ResponseEntity<ProductionResponse>> result =
                productionController.calculate(productId, quantity);

        StepVerifier.create(result)
                .assertNext(res -> {

                    assert(res.getBody() == response);

                })
                .verifyComplete();

        verify(productionService).calculate(productId, quantity);

        verify(logging, atLeastOnce())
                .info(contains("INICIO"), any(), any(), any());
    }
}
