package com.villenetsystem.ecommerce_backend.auth.infrastructure.security;

public record AuthenticatedUser(
        String userId,
        String email
) {
}
