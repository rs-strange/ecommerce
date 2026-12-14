package com.villenetsystem.ecommerce_backend.auth.domain.port;

import com.villenetsystem.ecommerce_backend.auth.domain.model.AuthUser;

import java.util.Optional;

public interface UserAuthRepository {

    Optional<AuthUser> findByEmail(String email);

    void save(AuthUser authUser);
    
}
