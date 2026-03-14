package com.ms.msbom.application.dto.production.out;

import java.util.List;

public record ProductionResponse(
        String product,
        Integer quantity,
        List<MaterialRequirement> materials
) {
}
