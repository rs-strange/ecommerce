package com.villenetsystem.ecommerce_backend.auth.domain.model;

import java.util.Set;
import java.util.UUID;

public record AuthUser(
        UUID id,
        String email,
        String password,
        Set<Rol> roles
) { }
