package com.villenetsystem.ecommerce_backend.users.application;

import com.villenetsystem.ecommerce_backend.users.domain.model.User;
import com.villenetsystem.ecommerce_backend.users.domain.exception.UserNotFoundException;
import com.villenetsystem.ecommerce_backend.users.domain.model.UserId;
import com.villenetsystem.ecommerce_backend.users.domain.port.UserRepository;
import com.villenetsystem.ecommerce_backend.users.infrastructure.controller.dto.UserResponse;

public class FindUserByIdUseCase {

    private final UserRepository userRepository;

    public FindUserByIdUseCase(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponse execute(String rawId){
        UserId userId = UserId.from(rawId);

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(rawId));

        return new UserResponse(user.getId().value().toString(),
                user.getEmail().getValue(),
                user.getStatus().name(),
                user.getCreatedAt().toString()
        );

    }
}
