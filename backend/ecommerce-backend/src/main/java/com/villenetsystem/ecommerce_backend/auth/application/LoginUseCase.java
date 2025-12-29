package com.villenetsystem.ecommerce_backend.auth.application;

import com.villenetsystem.ecommerce_backend.auth.domain.exception.InvalidCredentialsException;
import com.villenetsystem.ecommerce_backend.auth.domain.model.AuthToken;
import com.villenetsystem.ecommerce_backend.auth.domain.model.Credentials;
import com.villenetsystem.ecommerce_backend.auth.domain.port.UserAuthRepository;
import org.springframework.security.crypto.password.PasswordEncoder;

public class LoginUseCase {

    private final UserAuthRepository userAuthRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    public LoginUseCase(UserAuthRepository userAuthRepository, PasswordEncoder passwordEncoder, TokenService tokenService) {
        this.userAuthRepository = userAuthRepository;
        this.passwordEncoder = passwordEncoder;
        this.tokenService = tokenService;
    }

    public AuthToken execute(Credentials credentials) {
        var user = userAuthRepository.findByEmail(credentials.email())
                .orElseThrow(InvalidCredentialsException::new);

        if (!passwordEncoder.matches(credentials.password(), user.password())) {
            throw new InvalidCredentialsException();
        }

        return tokenService.generateToken(user.id(), user.email());
    }

}
