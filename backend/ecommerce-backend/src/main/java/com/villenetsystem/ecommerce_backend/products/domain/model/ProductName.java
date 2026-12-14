package com.villenetsystem.ecommerce_backend.products.domain.model;


public record ProductName(String value) {

    public static ProductName from(String value) {

        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Product name is required.");
        }

        String normalized = value.trim();

        if (normalized.length() > 150) {
            throw new IllegalArgumentException(
                    "Product name too long. Max 150 characters."
            );
        }

        return new ProductName(normalized);
    }
}
