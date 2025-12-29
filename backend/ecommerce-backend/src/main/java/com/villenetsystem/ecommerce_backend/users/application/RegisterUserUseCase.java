package com.villenetsystem.ecommerce_backend.users.application;

import com.villenetsystem.ecommerce_backend.users.domain.model.User;
import com.villenetsystem.ecommerce_backend.users.domain.exception.UserAlreadyExistsException;
import com.villenetsystem.ecommerce_backend.users.domain.model.Email;
import com.villenetsystem.ecommerce_backend.users.domain.port.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RegisterUserUseCase {

    private static final Logger LOGGER = LoggerFactory.getLogger(RegisterUserUseCase.class);

    private final UserRepository userRepository;

    public RegisterUserUseCase(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    /**
     *
     * @param rawEmail
     * @return
     */
    public void execute(String rawEmail){
        Email email = new Email(rawEmail);
        if(userRepository.existsByEmail(email)){
            throw new UserAlreadyExistsException(email.getValue());
        }
        LOGGER.info("Creating user with email {}", email.getValue());
        User user = User.create(email);
        userRepository.save(user);
    }

}
