package com.villenetsystem.ecommerce_backend.products.domain.model;


public record ProductStock(int value) {

    public static ProductStock from(int value){
        if(value < 0) {
            throw new IllegalArgumentException("EL stock del producto no debe ser negativo");
        }
        return new ProductStock(value);
    }

    public ProductStock increase(int quantity) {
    if (quantity <= 0) {
        throw new IllegalArgumentException("La cantidad debe ser positiva");
    }

        return new ProductStock(Math.addExact(this.value, quantity));
    }

    public ProductStock decrease(int quantity){
        if(quantity <= 0){
            throw new IllegalArgumentException("La cantidad debe ser positiva.");
        }
        if(quantity > this.value){
            throw new IllegalArgumentException("Sin stock suficiente.");
        }
        return new ProductStock(this.value - quantity);
    }

}
