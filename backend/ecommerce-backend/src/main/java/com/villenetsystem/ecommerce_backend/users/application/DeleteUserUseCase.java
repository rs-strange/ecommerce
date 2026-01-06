package com.villenetsystem.ecommerce_backend.users.application;

import com.villenetsystem.ecommerce_backend.users.domain.exception.UserNotFoundException;
import com.villenetsystem.ecommerce_backend.users.domain.model.UserId;
import com.villenetsystem.ecommerce_backend.users.domain.port.UserRepository;

public class DeleteUserUseCase {

    private final UserRepository userRepository;

    public DeleteUserUseCase(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void execute(String id){
        UserId userId = UserId.from(id);
        if(!userRepository.existsById(userId)){
            throw new UserNotFoundException(id);
        }

        userRepository.deleteById(userId);
    }

}
