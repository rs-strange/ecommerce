package com.villenetsystem.ecommerce_backend.products.domain.model;

public record ProductStock(int value) {

    public static ProductStock from(int value){
        if(value < 0) {
            throw new IllegalArgumentException("Product stock cannot be negative.");
        }
        return new ProductStock(value);
    }

    public ProductStock increase(int quantity){
        if(quantity <= 0){
            throw new IllegalArgumentException("Quantity must be positive.");
        }
        return new ProductStock(this.value + quantity);
    }

    public ProductStock decrease(int quantity){
        if(quantity <= 0){
            throw new IllegalArgumentException("Quantity must be positive.");
        }
        if(quantity > this.value){
            throw new IllegalArgumentException("Not enough stock.");
        }
        return new ProductStock(this.value - quantity);
    }

}
