package com.ms.msbom.application.dto.production.out;

public record MaterialRequirement(
        String material,
        Integer required
) {
}
