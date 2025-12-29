package com.villenetsystem.ecommerce_backend.users.infrastructure.controller.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record RegisterUserRequest (

        @NotBlank
        @Email(message = "Invalid email format")
        String email
){

}
