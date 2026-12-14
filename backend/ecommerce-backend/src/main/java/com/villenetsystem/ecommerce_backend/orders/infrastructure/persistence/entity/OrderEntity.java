package com.villenetsystem.ecommerce_backend.orders.infrastructure.persistence.entity;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import com.villenetsystem.ecommerce_backend.orders.domain.model.Order;
import com.villenetsystem.ecommerce_backend.orders.domain.model.OrderStatus;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;


@Entity
@Table(name = "orders")
public class OrderEntity {

    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal total;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @OneToMany(
            mappedBy = "order",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<OrderItemEntity> items = new ArrayList<>();

    protected OrderEntity() {
    }

    public static OrderEntity from(Order order) {
        OrderEntity entity = new OrderEntity();

        entity.id = order.getId().value();
        entity.userId = order.getUserId().value();
        entity.status = order.getStatus();
        entity.total = order.total();
        entity.createdAt = order.getCreatedAt();

        entity.items = order.getItems().stream()
        .map(item -> OrderItemEntity.from(item, entity))
        .collect(Collectors.toCollection(ArrayList::new));

        return entity;
    }
}

