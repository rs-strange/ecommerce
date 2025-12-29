package com.villenetsystem.ecommerce_backend.users.infrastructure.controller;

import com.villenetsystem.ecommerce_backend.users.application.FindUserByIdUseCase;
import com.villenetsystem.ecommerce_backend.users.application.RegisterUserUseCase;
import com.villenetsystem.ecommerce_backend.users.infrastructure.controller.dto.RegisterUserRequest;
import com.villenetsystem.ecommerce_backend.users.infrastructure.controller.dto.UserResponse;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static com.villenetsystem.ecommerce_backend.users.infrastructure.controller.UserApiPaths.BASE_PATH;

@RestController
@RequestMapping(BASE_PATH)
public class UserController {

    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    private final RegisterUserUseCase registerUserUseCase;

    private final FindUserByIdUseCase findUserByIdUseCase;

    public UserController(RegisterUserUseCase registerUserUseCase, FindUserByIdUseCase findUserByIdUseCase) {
        this.registerUserUseCase = registerUserUseCase;
        this.findUserByIdUseCase = findUserByIdUseCase;
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> findById(@PathVariable String id){
        logger.info("API findById user called ...");
        UserResponse response = findUserByIdUseCase.execute(id);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<Void> create(@Valid @RequestBody RegisterUserRequest request){
        logger.info("API create user called ...");
        registerUserUseCase.execute(request.email());
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

}
