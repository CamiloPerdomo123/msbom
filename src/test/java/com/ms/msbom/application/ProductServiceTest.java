package com.ms.msbom.application;

import com.ms.msbom.application.dto.product.in.ProductRequest;
import com.ms.msbom.application.dto.product.out.ProductResponse;
import com.ms.msbom.application.impl.ProductService;
import com.ms.msbom.infrastructure.repository.entity.Product;
import com.ms.msbom.infrastructure.repository.persistence.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    private ProductRequest request;

    @BeforeEach
    void setUp() {
        request = new ProductRequest("Zapato");
    }

    @Test
    void createProduct_shouldSaveProduct_whenProductDoesNotExist() {

        Product entity = new Product();
        entity.setId(1L);
        entity.setName("Zapato");

        when(productRepository.existsByName("Zapato"))
                .thenReturn(Mono.just(false));

        when(productRepository.save(any()))
                .thenReturn(Mono.just(entity));

        Mono<ProductResponse> result = productService.createProduct(request);

        StepVerifier.create(result)
                .assertNext(response -> {

                    assert response.name().equals("Zapato");

                })
                .verifyComplete();

        verify(productRepository).existsByName("Zapato");
        verify(productRepository).save(any());
    }

    @Test
    void createProduct_shouldThrowException_whenProductExists() {

        when(productRepository.existsByName("Zapato"))
                .thenReturn(Mono.just(true));

        Mono<ProductResponse> result = productService.createProduct(request);

        StepVerifier.create(result)
                .expectError(ApplicationException.class)
                .verify();

        verify(productRepository).existsByName("Zapato");
        verify(productRepository, never()).save(any());
    }
}
