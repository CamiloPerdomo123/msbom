package com.ms.msbom.infrastructure.repository.entity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Setter
@Getter
@Table("PRODUCTS")
public class Product {

    @Id
    private Long id;

    private String name;
}
