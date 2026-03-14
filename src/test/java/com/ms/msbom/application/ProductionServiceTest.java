package com.ms.msbom.application;

import com.ms.msbom.application.impl.ProductionService;
import com.ms.msbom.application.dto.production.out.ProductionResponse;
import com.ms.msbom.infrastructure.repository.entity.Material;
import com.ms.msbom.infrastructure.repository.entity.Product;
import com.ms.msbom.infrastructure.repository.persistence.MaterialRepository;
import com.ms.msbom.infrastructure.repository.persistence.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductionServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private MaterialRepository materialRepository;

    @InjectMocks
    private ProductionService productionService;

    private Product product;
    private Material material1;
    private Material material2;

    @BeforeEach
    void setUp() {

        product = new Product();
        product.setId(1L);
        product.setName("Zapato");

        material1 = new Material();
        material1.setMaterial("Cuero");
        material1.setQuantity(2);

        material2 = new Material();
        material2.setMaterial("Suela");
        material2.setQuantity(1);
    }

    @Test
    void calculate_shouldReturnProductionResponse() {

        Long productId = 1L;
        Integer quantity = 10;

        when(productRepository.findById(productId))
                .thenReturn(Mono.just(product));

        when(materialRepository.findByProductId(productId))
                .thenReturn(Flux.just(material1, material2));

        Mono<ProductionResponse> result =
                productionService.calculate(productId, quantity);

        StepVerifier.create(result)
                .assertNext(response -> {

                    assert response.product().equals("Zapato");
                    assert response.quantity().equals(10);
                    assert response.materials().size() == 2;

                })
                .verifyComplete();

        verify(productRepository).findById(productId);
        verify(materialRepository).findByProductId(productId);
    }
}