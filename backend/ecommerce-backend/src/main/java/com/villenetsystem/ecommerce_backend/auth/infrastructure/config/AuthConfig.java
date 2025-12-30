package com.villenetsystem.ecommerce_backend.auth.infrastructure.config;

import com.villenetsystem.ecommerce_backend.auth.application.LoginUseCase;
import com.villenetsystem.ecommerce_backend.auth.application.TokenService;
import com.villenetsystem.ecommerce_backend.auth.domain.port.UserAuthRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AuthConfig {

    @Bean
    LoginUseCase loginUseCase(
            UserAuthRepository userAuthRepository,
            PasswordEncoder passwordEncoder,
            TokenService tokenService
    ) {
        return new LoginUseCase(
                userAuthRepository,
                passwordEncoder,
                tokenService
        );
    }
}

