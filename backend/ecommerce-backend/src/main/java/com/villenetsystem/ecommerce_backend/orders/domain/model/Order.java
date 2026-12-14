package com.villenetsystem.ecommerce_backend.orders.domain.model;

import com.villenetsystem.ecommerce_backend.users.domain.model.UserId;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Collections;
import java.util.List;

public class Order {

    private final OrderId id;
    private final UserId userId;
    private final List<OrderItem> items;
    private OrderStatus status;
    private final BigDecimal total;
    private final Instant createdAt;

    private Order(
            OrderId id,
            UserId userId,
            List<OrderItem> items,
            OrderStatus status,
            Instant createdAt
    ) {
        this.id = id;
        this.userId = userId;
        
        this.items = List.copyOf(items);
        
        this.status = status;
        this.createdAt = createdAt;
        this.total = calculateTotal(this.items);
    }

    public static Order create(UserId userId, List<OrderItem> items) {
    if (userId == null) {
        throw new IllegalArgumentException("El usuario es obligatorio");
    }

    if (items == null || items.isEmpty()) {
        throw new IllegalArgumentException(
                "La orden debe tener por lo menos un item"
        );
    }

    return new Order(
            OrderId.newId(),
            userId,
            items,
            OrderStatus.CREATED,
            Instant.now()
    );
}

    private BigDecimal calculateTotal(List<OrderItem> items) {
        return items.stream()
                .map(OrderItem::subtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public OrderId getId() {
        return id;
    }

    public BigDecimal total() {
        return total;
    }

    public void confirm() {
        this.status = OrderStatus.CONFIRMED;
    }

    public UserId getUserId() {
    return userId;
}

public List<OrderItem> getItems() {
    return Collections.unmodifiableList(items);
}

public OrderStatus getStatus() {
    return status;
}

public Instant getCreatedAt() {
    return createdAt;
}


}
