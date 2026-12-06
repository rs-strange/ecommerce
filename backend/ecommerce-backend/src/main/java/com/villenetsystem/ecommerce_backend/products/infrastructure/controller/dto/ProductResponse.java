package com.villenetsystem.ecommerce_backend.products.infrastructure.controller.dto;

import com.villenetsystem.ecommerce_backend.products.domain.model.Product;

import java.math.BigDecimal;

public record ProductResponse(
        String id,
        String name,
        BigDecimal price,
        int stock,
        String status
) {
    public static ProductResponse from(Product product) {
        return new ProductResponse(
                product.getId().value(),
                product.getName().value(),
                product.getPrice().value(),
                product.getStock().value(),
                product.getStatus().name()
        );
    }
}
