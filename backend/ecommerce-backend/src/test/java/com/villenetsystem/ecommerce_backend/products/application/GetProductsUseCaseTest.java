package com.villenetsystem.ecommerce_backend.products.application;

import com.villenetsystem.ecommerce_backend.products.domain.model.Product;
import com.villenetsystem.ecommerce_backend.products.domain.model.ProductStatus;
import com.villenetsystem.ecommerce_backend.products.domain.port.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetProductsUseCaseTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private GetProductsUseCase getProductsUseCase;

    @Test
    void should_return_only_visible_products() {

        Product active = Product.from(
                UUID.fromString("1"), "Laptop", BigDecimal.TEN, 5, ProductStatus.ACTIVE, Instant.now()
        );

        Product deleted = Product.from(
                UUID.fromString("2"), "Mouse", BigDecimal.ONE, 10, ProductStatus.DELETED, Instant.now()
        );

        when(productRepository.findByStatusNot(ProductStatus.DELETED))
                .thenReturn(List.of(active));

        List<Product> result = getProductsUseCase.execute();

        assertEquals(1, result.size());
        assertEquals("Laptop", result.get(0).getName().value());
    }
}
