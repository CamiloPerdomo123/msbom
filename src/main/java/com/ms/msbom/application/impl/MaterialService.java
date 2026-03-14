package com.ms.msbom.application.impl;

import com.ms.msbom.application.dto.materials.in.MaterialRequest;
import com.ms.msbom.application.dto.materials.out.MaterialResponse;
import com.ms.msbom.application.enums.MaterialEnums;
import com.ms.msbom.application.port.interactor.IMaterialService;
import com.ms.msbom.infrastructure.mappers.MaterialMapper;
import com.ms.msbom.infrastructure.repository.persistence.MaterialRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class MaterialService implements IMaterialService {

    private final MaterialRepository materialRepository;

    @Override
    public Mono<MaterialResponse> create(MaterialRequest materialRequest, Long productId) {

        return materialRepository
                .save(MaterialMapper.toEntity(
                        MaterialMapper.toModel(materialRequest, productId)
                ))
                .map(saved -> new MaterialResponse(MaterialEnums.MATERIAL_SUCCESS.getMessage()));
    }
}
