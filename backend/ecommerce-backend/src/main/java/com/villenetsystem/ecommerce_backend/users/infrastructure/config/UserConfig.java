package com.villenetsystem.ecommerce_backend.users.infrastructure.config;

import com.villenetsystem.ecommerce_backend.users.application.DeleteUserUseCase;
import com.villenetsystem.ecommerce_backend.users.application.FindUserByIdUseCase;
import com.villenetsystem.ecommerce_backend.users.application.RegisterUserUseCase;
import com.villenetsystem.ecommerce_backend.users.domain.port.UserRepository;
import com.villenetsystem.ecommerce_backend.users.infrastructure.persistence.JpaUserRepositoryAdapter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UserConfig {

    @Bean
    RegisterUserUseCase registerUserUseCase(UserRepository userRepository) {
        return new RegisterUserUseCase(userRepository);
    }

    @Bean
    FindUserByIdUseCase findUserByIdUseCase(UserRepository userRepository) {
        return new FindUserByIdUseCase(userRepository);
    }

    @Bean
    DeleteUserUseCase deleteUserUseCase(UserRepository userRepository) {
        return new DeleteUserUseCase(userRepository);
    }

    @Bean
    public UserRepository userRepository(
            JpaUserRepositoryAdapter adapter
    ) {
        return adapter;
    }

}
