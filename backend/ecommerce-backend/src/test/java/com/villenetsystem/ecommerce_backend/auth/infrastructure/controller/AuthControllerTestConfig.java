package com.villenetsystem.ecommerce_backend.auth.infrastructure.controller;

import com.villenetsystem.ecommerce_backend.auth.application.LoginUseCase;
import org.mockito.Mockito;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;

@TestConfiguration
public class AuthControllerTestConfig {

    @Bean
    public LoginUseCase loginUseCase(){
        return Mockito.mock(LoginUseCase.class);
    }

}
