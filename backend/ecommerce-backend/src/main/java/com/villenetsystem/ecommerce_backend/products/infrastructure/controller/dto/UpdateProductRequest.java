package com.villenetsystem.ecommerce_backend.products.infrastructure.controller.dto;

import com.villenetsystem.ecommerce_backend.products.domain.model.ProductStatus;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record UpdateProductRequest(
        @NotBlank String name,
        @NotNull BigDecimal price,
        @Min(0) int stock,
        @NotNull
        ProductStatus status
) { }
