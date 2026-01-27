package com.villenetsystem.ecommerce_backend.orders.application.command;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record CreateOrderItemCommand(
    @NotBlank
    String productId,

    @Min(1)
    int quantity
) { }
