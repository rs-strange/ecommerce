package com.villenetsystem.ecommerce_backend.orders.domain.model;

import java.util.UUID;
public class OrderId {

    private final UUID value;

    private OrderId(UUID value) {
        this.value = value;
    }

    public static OrderId newId() {
        return new OrderId(UUID.randomUUID());
    }

    public static OrderId from(UUID value) {
        if (value == null) {
            throw new IllegalArgumentException(
                    "El valor de OrderId no puede ser null"
            );
        }

        return new OrderId(value);
    }

    public UUID value() {
        return value;
    }
}