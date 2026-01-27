package com.villenetsystem.ecommerce_backend.orders.infrastructure.controller.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record CreateOrderItemRequest(

        @NotBlank(message = "Product id is required")
        String productId,

        @Min(value = 1, message = "Quantity must be at least 1")
        int quantity

) {
}
