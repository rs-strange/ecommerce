package com.villenetsystem.ecommerce_backend.users.application;

import java.util.UUID;

import com.villenetsystem.ecommerce_backend.users.domain.exception.UserNotFoundException;
import com.villenetsystem.ecommerce_backend.users.domain.model.UserId;
import com.villenetsystem.ecommerce_backend.users.domain.port.UserRepository;


public class DeleteUserUseCase {

    private final UserRepository userRepository;

    public DeleteUserUseCase(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void execute(UserId userId) {
        if (!userRepository.existsById(userId)) {
            throw new UserNotFoundException(userId.value().toString());
        }

        userRepository.deleteById(userId);
    }
}
