package com.villenetsystem.ecommerce_backend.users.infrastructure.controller.dto;

public record UserResponse(
    String id,
    String email,
    String status,
    String createdAt
){}