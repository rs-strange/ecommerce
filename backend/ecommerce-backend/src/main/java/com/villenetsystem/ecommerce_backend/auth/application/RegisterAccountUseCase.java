package com.villenetsystem.ecommerce_backend.auth.application;

import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

import com.villenetsystem.ecommerce_backend.auth.domain.model.AuthUser;
import com.villenetsystem.ecommerce_backend.auth.domain.model.Rol;
import com.villenetsystem.ecommerce_backend.auth.domain.port.UserAuthRepository;
import com.villenetsystem.ecommerce_backend.users.domain.exception.UserAlreadyExistsException;
import com.villenetsystem.ecommerce_backend.users.domain.model.Email;
import com.villenetsystem.ecommerce_backend.users.domain.model.User;
import com.villenetsystem.ecommerce_backend.users.domain.port.UserRepository;

public class RegisterAccountUseCase {

    private static final Logger LOGGER =
    LoggerFactory.getLogger(RegisterAccountUseCase.class);

    private final UserRepository userRepository;
    private final UserAuthRepository userAuthRepository;
    private final PasswordEncoder passwordEncoder;

    public RegisterAccountUseCase(
        UserRepository userRepository,
        UserAuthRepository userAuthRepository,
        PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.userAuthRepository = userAuthRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public void execute(String rawEmail, String rawPassword) {

        Email email = new Email(rawEmail);

        if (userRepository.existsByEmail(email)) {
            throw new UserAlreadyExistsException(email.getValue());
        }

        User user = User.create(email);

        AuthUser authUser = new AuthUser(
            user.getId().value(),
            email.getValue(),
            passwordEncoder.encode(rawPassword),
            Set.of(Rol.ROLE_USER)
        );

        userRepository.save(user);
        userAuthRepository.save(authUser);

        LOGGER.info("Account registered successfully with email {}",
                    email.getValue());
    }
}
