package com.villenetsystem.ecommerce_backend.auth.infrastructure.security;

public record AuthUser(
        String id,
        String email,
        String password
) {
}
