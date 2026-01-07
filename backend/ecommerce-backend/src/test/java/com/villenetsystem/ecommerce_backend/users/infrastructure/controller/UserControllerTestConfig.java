package com.villenetsystem.ecommerce_backend.users.infrastructure.controller;

import com.villenetsystem.ecommerce_backend.users.application.DeleteUserUseCase;
import com.villenetsystem.ecommerce_backend.users.application.FindUserByIdUseCase;
import com.villenetsystem.ecommerce_backend.users.application.RegisterUserUseCase;
import org.mockito.Mockito;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;

@TestConfiguration
public class UserControllerTestConfig {

    @Bean
    public RegisterUserUseCase registerUserUseCase() {
        return Mockito.mock(RegisterUserUseCase.class);
    }

    @Bean
    public FindUserByIdUseCase findUserByIdUseCase() {
        return Mockito.mock(FindUserByIdUseCase.class);
    }

    @Bean
    public DeleteUserUseCase deleteUserUseCase(){ return Mockito.mock(DeleteUserUseCase.class); }

}