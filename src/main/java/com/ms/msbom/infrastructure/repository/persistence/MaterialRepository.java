package com.ms.msbom.infrastructure.repository.persistence;

import com.ms.msbom.infrastructure.repository.entity.Material;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface MaterialRepository extends ReactiveCrudRepository<Material, Long> {

    Flux<Material> findByProductId(Long productId);
}
