package com.villenetsystem.ecommerce_backend.auth.infrastructure.controller;

import com.villenetsystem.ecommerce_backend.auth.application.LoginUseCase;
import com.villenetsystem.ecommerce_backend.auth.domain.model.Credentials;
import com.villenetsystem.ecommerce_backend.auth.infrastructure.controller.dto.LoginRequest;
import com.villenetsystem.ecommerce_backend.auth.infrastructure.controller.dto.LoginResponse;
import com.villenetsystem.ecommerce_backend.auth.infrastructure.security.user.AuthenticatedUser;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(AuthApiPaths.AUTH_PATH)
public class AuthController {

    Logger logger = LoggerFactory.getLogger(AuthController.class);

    private final LoginUseCase loginUseCase;

    public AuthController(LoginUseCase loginUseCase){
        this.loginUseCase = loginUseCase;
    }

    @GetMapping("/me")
    public ResponseEntity<String> me(@AuthenticationPrincipal AuthenticatedUser user){
        return ResponseEntity.ok(user.getId().concat("-Que hay de nuevo perro."));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest loginRequest){
        logger.info("API login user called ...");
        var token = loginUseCase.execute(
                new Credentials(loginRequest.email(), loginRequest.password())
        );

        return ResponseEntity.ok(new LoginResponse(token.value()));
    }

    /* seguir con : Separar endpoints públicos vs protegidos */

}
