package com.ms.msbom.infrastructure.repository.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Setter
@Getter
@Table("MATERIALS")
public class Material {

    @Id
    private Long id;

    private String material;

    private Integer quantity;

    private Long productId;
}
