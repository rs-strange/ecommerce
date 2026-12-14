package com.villenetsystem.ecommerce_backend.products.domain.model;

import java.util.Objects;
import java.util.UUID;


public final class ProductId {

    private final UUID value;

    private ProductId(UUID value) {
        this.value = value;
    }

    public static ProductId newId() {
        return new ProductId(UUID.randomUUID());
    }

    public static ProductId from(UUID value) {
        if (value == null) {
            throw new IllegalArgumentException("ProductId cannot be null or blank");
        }

        return new ProductId(value);
    }

    public UUID value() {
        return value;
    }
}
