package com.villenetsystem.ecommerce_backend.Order.application.command;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record CreateOrderItemCommand(
    @NotBlank
    String productId,

    @Min(1)
    int quantity
) { }
