package com.villenetsystem.ecommerce_backend.products.application;

import com.villenetsystem.ecommerce_backend.products.domain.exception.ProductDeletedException;
import com.villenetsystem.ecommerce_backend.products.domain.exception.ProductNotFoundException;
import com.villenetsystem.ecommerce_backend.products.domain.model.Product;
import com.villenetsystem.ecommerce_backend.products.domain.model.ProductId;
import com.villenetsystem.ecommerce_backend.products.domain.model.ProductStatus;
import com.villenetsystem.ecommerce_backend.products.domain.port.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
class GetProductByIdUseCaseTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private GetProductByIdUseCase getProductByIdUseCase;

    @Test
    void should_throw_not_found_when_product_is_deleted() {

        Product deletedProduct = Product.from(
                UUID.fromString("1"),
                "Laptop",
                BigDecimal.TEN,
                5,
                ProductStatus.DELETED,
                Instant.now()
        );

        when(productRepository.findById(any(ProductId.class)))
                .thenReturn(Optional.of(deletedProduct));

        assertThrows(ProductDeletedException.class,
                () -> getProductByIdUseCase.execute("1"));
    }
}
