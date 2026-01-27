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

    public static ProductId from(String value){
        if(value == null || value.isBlank()){
            throw new IllegalArgumentException("ProductId value cannot be null or blank");
        }

        return new ProductId(value);
    }

    public String value() {
        return value;
    }
}
