package com.villenetsystem.ecommerce_backend.products.domain.model;

import java.math.BigDecimal;


public record ProductPrice(BigDecimal value) {

    public static ProductPrice from(BigDecimal value) {
        if (value == null || value.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Product price must be greater than zero."
            );
        }

        if (value.scale() > 2) {
            throw new IllegalArgumentException(
                    "Product price cannot have more than 2 decimal places."
            );
        }

        return new ProductPrice(value);
    }
}