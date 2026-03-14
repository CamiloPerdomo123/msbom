package com.ms.msbom.application;

import com.ms.msbom.application.dto.materials.in.MaterialRequest;
import com.ms.msbom.application.dto.materials.out.MaterialResponse;
import com.ms.msbom.application.enums.MaterialEnums;
import com.ms.msbom.application.impl.MaterialService;
import com.ms.msbom.infrastructure.repository.entity.Material;
import com.ms.msbom.infrastructure.repository.persistence.MaterialRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MaterialServiceTest {

    @Mock
    private MaterialRepository materialRepository;

    @InjectMocks
    private MaterialService materialService;

    private MaterialRequest request;

    @BeforeEach
    void setUp() {
        request = new MaterialRequest("Cuero", 200);
    }

    @Test
    void create_shouldReturnMaterialResponse() {

        Long productId = 1L;

        Material entity = new Material();
        entity.setId(1L);

        when(materialRepository.save(any()))
                .thenReturn(Mono.just(entity));

        Mono<MaterialResponse> result =
                materialService.create(request, productId);

        StepVerifier.create(result)
                .assertNext(response -> {

                    assert response.message()
                            .equals(MaterialEnums.MATERIAL_SUCCESS.getMessage());

                })
                .verifyComplete();

        verify(materialRepository).save(any());
    }
}
