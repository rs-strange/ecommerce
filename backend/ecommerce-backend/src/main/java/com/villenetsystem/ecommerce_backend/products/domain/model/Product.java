package com.villenetsystem.ecommerce_backend.products.domain.model;

import java.math.BigDecimal;
import java.time.Instant;

public class Product {

    private final ProductId id;
    private final ProductName name;
    private ProductPrice price;
    private ProductStock stock;
    private ProductStatus status;
    private final Instant createdAt;

    private Product(ProductId id,
                    ProductName name,
                    ProductPrice price,
                    ProductStock stock,
                    ProductStatus status,
                    Instant createdAt) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.status = status;
        this.createdAt = createdAt;
    }

    public static Product create(String name, BigDecimal price, int stock) {
        return new Product(ProductId.newId(), ProductName.from(name), ProductPrice.from(price), ProductStock.from(stock), ProductStatus.ACTIVE, Instant.now());
    }

    /* Behavior */

    public void changePrice(BigDecimal newPrice) {
        this.price = ProductPrice.from(newPrice);
    }

    public void addStock(int quantity) {
        this.stock = this.stock.increase(quantity);
    }

    public void removeStock(int quantity) {
        this.stock = this.stock.decrease(quantity);
    }

    public void deactivate() {
        this.status = ProductStatus.INACTIVE;
    }
    /* Getters */

    public ProductId getId() {
        return id;
    }

    public ProductName getName() {
        return name;
    }

    public ProductPrice getPrice() {
        return price;
    }

    public ProductStock getStock() {
        return stock;
    }

    public ProductStatus getStatus() {
        return status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
