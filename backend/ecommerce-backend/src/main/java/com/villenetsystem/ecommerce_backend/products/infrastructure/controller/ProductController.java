package com.villenetsystem.ecommerce_backend.products.infrastructure.controller;

import com.villenetsystem.ecommerce_backend.products.application.*;
import com.villenetsystem.ecommerce_backend.products.domain.model.Product;
import com.villenetsystem.ecommerce_backend.products.infrastructure.controller.dto.CreateProductRequest;
import com.villenetsystem.ecommerce_backend.products.infrastructure.controller.dto.CreateProductResponse;
import com.villenetsystem.ecommerce_backend.products.infrastructure.controller.dto.ProductResponse;
import com.villenetsystem.ecommerce_backend.products.infrastructure.controller.dto.UpdateProductRequest;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.villenetsystem.ecommerce_backend.products.infrastructure.controller.ProductApiPaths.BASE_PRODUCT_PATH;

@RestController
@RequestMapping(BASE_PRODUCT_PATH)
public class ProductController {

    Logger logger = LoggerFactory.getLogger(ProductController.class);

    private final CreateProductUseCase createProductUseCase;

    private final GetProductsUseCase getProductsUseCase;

    private final GetProductByIdUseCase getProductByIdUseCase;

    private final UpdateProductUseCase updateProductUseCase;

    private final DeleteProductUseCase deleteProductUseCase;

    public ProductController(CreateProductUseCase createProductUseCase,
                             GetProductsUseCase getProductsUseCase,
                             GetProductByIdUseCase getProductByIdUseCase,
                             UpdateProductUseCase updateProductUseCase,
                             DeleteProductUseCase deleteProductUseCase) {
        this.createProductUseCase = createProductUseCase;
        this.getProductsUseCase = getProductsUseCase;
        this.getProductByIdUseCase = getProductByIdUseCase;
        this.updateProductUseCase = updateProductUseCase;
        this.deleteProductUseCase = deleteProductUseCase;
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CreateProductResponse> create(
            @Valid @RequestBody CreateProductRequest request) {
        logger.info("API create product called ...");
        String id = createProductUseCase.execute(
                request.name(),
                request.price(),
                request.stock()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new CreateProductResponse(id));
    }

    @GetMapping
    public ResponseEntity<List<ProductResponse>> getAllActive() {
        logger.info("API getAll product called ...");
        List<ProductResponse> response = getProductsUseCase.execute()
                .stream()
                .map(ProductResponse::from)
                .toList();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getById(@PathVariable String id) {
        logger.info("API getById product called ...");
        Product product = getProductByIdUseCase.execute(id);

        return ResponseEntity.ok(ProductResponse.from(product));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> update(@PathVariable String id, @Valid @RequestBody UpdateProductRequest request) {
        updateProductUseCase.execute(id, request.name(), request.price(), request.stock() , request.status());

        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        logger.info("API delete product called ...");
        deleteProductUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }
}
