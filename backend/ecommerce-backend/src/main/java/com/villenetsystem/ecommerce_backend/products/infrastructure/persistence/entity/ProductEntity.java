package com.villenetsystem.ecommerce_backend.products.infrastructure.persistence.entity;

import com.villenetsystem.ecommerce_backend.products.domain.model.Product;
import com.villenetsystem.ecommerce_backend.products.domain.model.ProductStatus;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "products")
public class ProductEntity {

    @Id
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "name", nullable = false, length = 150)
    private String name;

    @Column(name = "price", nullable = false, precision = 15, scale = 2)
    private BigDecimal price;

    @Column(name = "stock", nullable = false)
    private int stock;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private ProductStatus status;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    /* JPA necesita constructor vacío */
    protected ProductEntity() {
    }

    /* DOMAIN → ENTITY */
    public static ProductEntity from(Product product) {
        ProductEntity entity = new ProductEntity();
        entity.id = product.getId().value();
        entity.name = product.getName().value();
        entity.price = product.getPrice().value();
        entity.stock = product.getStock().value();
        entity.status = product.getStatus();
        entity.createdAt = product.getCreatedAt();
        return entity;
    }

    public void setStatus(ProductStatus status) {
        this.status = status;
    }

    /* ENTITY → DOMAIN */
    public Product toDomain() {
        return Product.from(
                this.id,
                this.name,
                this.price,
                this.stock,
                this.status,
                this.createdAt
        );
    }
}
