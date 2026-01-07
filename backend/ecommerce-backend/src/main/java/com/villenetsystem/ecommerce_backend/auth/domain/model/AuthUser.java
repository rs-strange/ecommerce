package com.villenetsystem.ecommerce_backend.auth.domain.model;

import java.util.Set;

public record AuthUser(
        String id,
        String email,
        String password,
        Set<Role> roles
) { }
