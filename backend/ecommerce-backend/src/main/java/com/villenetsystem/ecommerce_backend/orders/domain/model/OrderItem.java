package com.villenetsystem.ecommerce_backend.orders.domain.model;

import com.villenetsystem.ecommerce_backend.products.domain.model.ProductId;

import java.math.BigDecimal;

public class OrderItem {
    private final ProductId productId;
    private final int quantity;
    private final BigDecimal price;
    private final BigDecimal subtotal;

    public OrderItem(ProductId productId, int quantity, BigDecimal price) {
        if(quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }

        this.productId = productId;
        this.quantity = quantity;
        this.price = price;
        this.subtotal = price.multiply(BigDecimal.valueOf(quantity));

    }

    public BigDecimal subtotal() {
        return subtotal;
    }
}
