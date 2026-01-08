package com.villenetsystem.ecommerce_backend.products.domain.model;

import java.util.UUID;

public final class ProductId {

    private final String value;

    private ProductId(String value) {
        this.value = value;
    }

    public static ProductId newId() {
        return new ProductId(UUID.randomUUID().toString());
    }

    public String value() {
        return value;
    }
}
