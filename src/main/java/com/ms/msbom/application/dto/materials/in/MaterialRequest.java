package com.ms.msbom.application.dto.materials.in;

public record MaterialRequest(
        String material,
        int quantity
) {
}
