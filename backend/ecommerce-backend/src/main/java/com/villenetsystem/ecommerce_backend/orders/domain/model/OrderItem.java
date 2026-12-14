package com.villenetsystem.ecommerce_backend.orders.domain.model;

import com.villenetsystem.ecommerce_backend.products.domain.model.ProductId;

import java.math.BigDecimal;


public class OrderItem {
    private final ProductId productId;
    private final int quantity;
    private final BigDecimal price;
    private final BigDecimal subtotal;

    public OrderItem(ProductId productId, int quantity, BigDecimal price) {
        if (productId == null) {
            throw new IllegalArgumentException("El producto es obligatorio");
        }

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "La cantidad debe ser mayor a cero"
            );
        }

        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El precio no es válido");
        }

        this.productId = productId;
        this.quantity = quantity;
        this.price = price;
        this.subtotal = price.multiply(BigDecimal.valueOf(quantity));
    }
    

    public BigDecimal subtotal() {
        return subtotal;
    }

    public ProductId getProductId() {
    return productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

}
