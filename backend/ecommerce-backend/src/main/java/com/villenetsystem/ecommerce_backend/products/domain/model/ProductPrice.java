package com.villenetsystem.ecommerce_backend.products.domain.model;

import java.math.BigDecimal;

public record ProductPrice (BigDecimal price) {

    public static ProductPrice from(BigDecimal value) {
        if(value == null || value.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Product price must be greater than zero.");
        }

        return new ProductPrice(value);
    }


}
