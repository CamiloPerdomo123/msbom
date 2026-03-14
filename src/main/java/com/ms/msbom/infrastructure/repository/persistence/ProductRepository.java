package com.ms.msbom.infrastructure.repository.persistence;

import com.ms.msbom.infrastructure.repository.entity.Product;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface ProductRepository extends ReactiveCrudRepository<Product, Long> {

    Mono<Boolean> existsByName(String name);
}
