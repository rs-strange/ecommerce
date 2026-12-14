package com.villenetsystem.ecommerce_backend.products.domain.model;

import com.villenetsystem.ecommerce_backend.products.domain.exception.ProductDeletedException;
import com.villenetsystem.ecommerce_backend.products.domain.exception.ProductNotFoundException;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;


public class Product {

    private final ProductId id;
    private ProductName name;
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

    public static Product from(
            UUID id,
            String name,
            BigDecimal price,
            int stock,
            ProductStatus status,
            Instant createdAt
    ) {
        return new Product(
                ProductId.from(id),
                ProductName.from(name),
                ProductPrice.from(price),
                ProductStock.from(stock),
                status,
                createdAt
        );
    }

    public void update(
        ProductName name,
        ProductPrice price,
        ProductStock stock,
        ProductStatus status
) {
    this.name = Objects.requireNonNull(name);
    this.price = Objects.requireNonNull(price);
    this.stock = Objects.requireNonNull(stock);
    this.status = Objects.requireNonNull(status);
}

    public void validateVisible() {
        
        System.out.println("Validando si el producto esta activo para su venta ...");
        if(this.status != ProductStatus.ACTIVE) {
            throw new ProductDeletedException(this.id.toString());
        }
    }

    public boolean isVisible() {
        return this.status != ProductStatus.DELETED;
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

    public void delete() {
        if (this.status == ProductStatus.DELETED) {
            throw new IllegalArgumentException("Product already deleted.");
        }
        this.status = ProductStatus.DELETED;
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
