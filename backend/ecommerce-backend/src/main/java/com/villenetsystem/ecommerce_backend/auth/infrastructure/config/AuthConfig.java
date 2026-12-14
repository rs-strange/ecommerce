package com.villenetsystem.ecommerce_backend.auth.infrastructure.config;

import com.villenetsystem.ecommerce_backend.auth.application.LoginUseCase;
import com.villenetsystem.ecommerce_backend.auth.application.RegisterAccountUseCase;
import com.villenetsystem.ecommerce_backend.auth.domain.port.UserAuthRepository;
import com.villenetsystem.ecommerce_backend.auth.infrastructure.security.JwtService;
import com.villenetsystem.ecommerce_backend.users.domain.port.UserRepository;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
    public class AuthConfig {

        @Bean
        LoginUseCase loginUseCase(
            UserAuthRepository userAuthRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService
        ) {
            return new LoginUseCase(
                userAuthRepository,
                passwordEncoder,
                jwtService
            );
        }

        @Bean
        RegisterAccountUseCase registerAccountUseCase(
            UserRepository userRepository,
            UserAuthRepository userAuthRepository,
            PasswordEncoder passwordEncoder
        ) {
            return new RegisterAccountUseCase(
                userRepository,
                userAuthRepository,
                passwordEncoder
            );
        }
    }

