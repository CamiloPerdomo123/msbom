package com.ms.msbom.infrastructure;

import com.ms.msbom.application.dto.materials.in.MaterialRequest;
import com.ms.msbom.application.dto.materials.out.MaterialResponse;
import com.ms.msbom.application.port.interactor.ILogging;
import com.ms.msbom.application.port.interactor.IMaterialService;
import com.ms.msbom.infrastructure.controller.MaterialController;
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
class MaterialControllerTest {

    @Mock
    private IMaterialService materialService;

    @Mock
    private ILogging logging;

    @InjectMocks
    private MaterialController materialController;

    private MaterialRequest request;
    private MaterialResponse response;

    @BeforeEach
    void setUp() {

        request = new MaterialRequest(
                "Cuero",
                200
        );

        response = new MaterialResponse(
                "Cuero"
        );
    }

    @Test
    void create_shouldReturnCreatedMaterial_andLogExecution() {

        Long productId = 1L;

        when(materialService.create(request, productId))
                .thenReturn(Mono.just(response));

        Mono<ResponseEntity<MaterialResponse>> result =
                materialController.create(request, productId);

        StepVerifier.create(result)
                .assertNext(res -> {

                    assert res.getStatusCode().value() == 201;
                    assert res.getBody().equals(response);

                })
                .verifyComplete();

        verify(materialService).create(request, productId);

        verify(logging).info(
                contains("INICIO"),
                any(),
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
