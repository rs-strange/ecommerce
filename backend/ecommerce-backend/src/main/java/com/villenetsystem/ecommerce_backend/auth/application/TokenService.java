package com.villenetsystem.ecommerce_backend.auth.application;

import com.villenetsystem.ecommerce_backend.auth.domain.model.AuthToken;

public interface TokenService {

    AuthToken generateToken(String userId, String email);

}
