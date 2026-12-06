package com.villenetsystem.ecommerce_backend.orders.domain.model;

import java.util.UUID;

public class OrderId {

    private final String value;

    private OrderId(String value) {
        this.value = value;
    }

    public static OrderId newId() {
        return new OrderId(UUID.randomUUID().toString());
    }

    public static OrderId from(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("OrderId value cannot be null or blank");

        }

        try{
            UUID.fromString(value);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid ORderId format.");
        }

        return new OrderId(value);
    }

    public String value() {
        return value;
    }

}
