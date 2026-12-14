package com.villenetsystem.ecommerce_backend.users.application;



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



import org.springframework.stereotype.Service;
import java.util.Set;


@Service
public class RegisterUserUseCase {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(RegisterUserUseCase.class);

    private final UserRepository userRepository;
    private final UserAuthRepository userAuthRepository;
    private final PasswordEncoder passwordEncoder;

    public RegisterUserUseCase(
            UserRepository userRepository,
            UserAuthRepository userAuthRepository,
            PasswordEncoder passwordEncoder
    ) {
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

        LOGGER.info("Creating user with email {}", email.getValue());

        User user = User.create(email);

        AuthUser authUser = new AuthUser(
                user.getId().value(),
                email.getValue(),
                passwordEncoder.encode(rawPassword),
                Set.of(Rol.ROLE_USER)
        );

        userRepository.save(user);
        userAuthRepository.save(authUser);
    }
}
