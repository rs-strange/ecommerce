package com.villenetsystem.ecommerce_backend.auth.application;

import com.villenetsystem.ecommerce_backend.auth.domain.exception.InvalidCredentialsException;
import com.villenetsystem.ecommerce_backend.auth.domain.model.AuthToken;
import com.villenetsystem.ecommerce_backend.auth.domain.model.Credentials;
import com.villenetsystem.ecommerce_backend.auth.domain.port.UserAuthRepository;
import com.villenetsystem.ecommerce_backend.auth.infrastructure.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;

public class LoginUseCase {

    private final UserAuthRepository userAuthRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public LoginUseCase(
            UserAuthRepository userAuthRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService
    ) {
        this.userAuthRepository = userAuthRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public AuthToken execute(Credentials credentials) {

        var user = userAuthRepository.findByEmail(credentials.email())
                .orElseThrow(InvalidCredentialsException::new);

        if (!passwordEncoder.matches(credentials.password(), user.password())) {
            throw new InvalidCredentialsException();
        }

        String token = jwtService.generateToken(
                user.id(),
                user.email(),
                user.roles()
        );

        return new AuthToken(token);
    }
}
