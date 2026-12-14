package com.villenetsystem.ecommerce_backend.users.infrastructure.controller;

import com.villenetsystem.ecommerce_backend.auth.infrastructure.security.user.AuthenticatedUser;
import com.villenetsystem.ecommerce_backend.users.application.DeleteUserUseCase;
import com.villenetsystem.ecommerce_backend.users.application.FindUserByIdUseCase;
import com.villenetsystem.ecommerce_backend.users.application.RegisterUserUseCase;
import com.villenetsystem.ecommerce_backend.users.domain.model.UserId;
import com.villenetsystem.ecommerce_backend.users.infrastructure.controller.dto.RegisterUserRequest;
import com.villenetsystem.ecommerce_backend.users.infrastructure.controller.dto.UserResponse;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.UUID;

import static com.villenetsystem.ecommerce_backend.users.infrastructure.controller.UserApiPaths.BASE_USER_PATH;

@RestController
@RequestMapping(BASE_USER_PATH)
public class UserController {

    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    private final RegisterUserUseCase registerUserUseCase;

    private final FindUserByIdUseCase findUserByIdUseCase;

    private final DeleteUserUseCase deleteUserUseCase;

    public UserController(RegisterUserUseCase registerUserUseCase, FindUserByIdUseCase findUserByIdUseCase, DeleteUserUseCase deleteUserUseCase) {
        this.registerUserUseCase = registerUserUseCase;
        this.findUserByIdUseCase = findUserByIdUseCase;
        this.deleteUserUseCase = deleteUserUseCase;
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<UserResponse> findById(@PathVariable UUID id){
        logger.info("API findById user called ...");
        UserResponse response = findUserByIdUseCase.execute(id);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<Void> create(@Valid @RequestBody RegisterUserRequest request){
        logger.info("API create user called ...");
        registerUserUseCase.execute(request.email(), request.password());
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {

        logger.info("API Delete llamada, con ID de usuario: {}", id);

        deleteUserUseCase.execute(UserId.from(id));

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/me")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<UserResponse> getCurrentUser(Authentication authentication){
        logger.info("API get current user called ...");
        AuthenticatedUser user = (AuthenticatedUser) authentication.getPrincipal();

        return ResponseEntity.ok(
                new UserResponse(user.getId().toString(), user.getUsername(), "OK", Instant.now().toString())
        );
    }
}
