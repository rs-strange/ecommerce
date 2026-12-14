package com.villenetsystem.ecommerce_backend.orders.infrastructure.persistence.entity;

import java.math.BigDecimal;
import java.util.UUID;

import com.villenetsystem.ecommerce_backend.orders.domain.model.OrderItem;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


@Entity
@Table(name = "order_items")
public class OrderItemEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "order_id", nullable = false)
    private OrderEntity order;

    @Column(name = "product_id", nullable = false)
    private UUID productId;

    @Column(nullable = false)
    private int quantity;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal price;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal subtotal;

    protected OrderItemEntity() {
    }

    public static OrderItemEntity from(
            OrderItem item,
            OrderEntity order
    ) {
        OrderItemEntity entity = new OrderItemEntity();
        entity.productId = item.getProductId().value();
        entity.quantity = item.getQuantity();
        entity.price = item.getPrice();
        entity.subtotal = item.getSubtotal();
        entity.order = order;

        return entity;
    }
}
