package com.villenetsystem.ecommerce_backend.orders.domain.model;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class OrderIdTest {

    @Test
    void should_create_new_order_id() {
        OrderId id = OrderId.newId();

        assertNotNull(id);
        assertDoesNotThrow(() -> UUID.fromString(id.value()));
    }

    @Test
    void should_create_from_valid_uuid() {
        String uuid = UUID.randomUUID().toString();

        OrderId id = OrderId.from(uuid);

        assertEquals(uuid, id.value());
    }

    @Test
    void should_fail_when_null() {
        assertThrows(IllegalArgumentException.class,
                () -> OrderId.from(null));
    }

    @Test
    void should_fail_when_blank() {
        assertThrows(IllegalArgumentException.class,
                () -> OrderId.from(" "));
    }

    @Test
    void should_fail_when_invalid_uuid() {
        assertThrows(IllegalArgumentException.class,
                () -> OrderId.from("123"));
    }
}
