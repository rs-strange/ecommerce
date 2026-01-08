package com.villenetsystem.ecommerce_backend.products.infrastructure.controller;

import com.villenetsystem.ecommerce_backend.products.application.CreateProductUseCase;
import com.villenetsystem.ecommerce_backend.products.infrastructure.controller.dto.CreateProductRequest;
import com.villenetsystem.ecommerce_backend.products.infrastructure.controller.dto.CreateProductResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final CreateProductUseCase createProductUseCase;

    public ProductController(CreateProductUseCase createProductUseCase) {
        this.createProductUseCase = createProductUseCase;
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CreateProductResponse> create(
            @Valid @RequestBody CreateProductRequest request
    ) {
        System.out.println("🔥 ProductController.create() INVOCADO");

        String id = createProductUseCase.execute(
                request.name(),
                request.price(),
                request.stock()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new CreateProductResponse(id));
    }

}
