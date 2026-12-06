package com.villenetsystem.ecommerce_backend.orders.infrastructure.controller.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record CreateOrderRequest(
        @NotEmpty(message = "Order must be contain at least one item")
        @Valid
        List<CreateOrderItemRequest> items
) {
}
