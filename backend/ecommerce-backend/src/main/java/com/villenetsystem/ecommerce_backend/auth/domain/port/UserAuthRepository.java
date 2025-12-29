package com.villenetsystem.ecommerce_backend.auth.domain.port;

import com.villenetsystem.ecommerce_backend.auth.infrastructure.security.AuthUser;

import java.util.Optional;

public interface UserAuthRepository {

    Optional<AuthUser> findByEmail(String email);

}
