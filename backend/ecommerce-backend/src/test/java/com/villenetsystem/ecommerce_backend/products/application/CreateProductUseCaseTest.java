package com.villenetsystem.ecommerce_backend.products.application;

import com.villenetsystem.ecommerce_backend.products.domain.model.Product;
import com.villenetsystem.ecommerce_backend.products.domain.port.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class CreateProductUseCaseTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private  CreateProductUseCase createProductUseCase;

    @Test
    void should_create_product_and_return_id() {

        String name = "Laptop";
        BigDecimal price = BigDecimal.valueOf(999.99);
        int stock = 10;

        String productId = createProductUseCase.execute(name, price, stock);

        assertNotNull(productId);

        verify(productRepository, times(1))
                .save(any(Product.class));
    }

    @Test
    void should_fail_when_price_is_negative() {
        assertThrows(IllegalArgumentException.class, () ->
                Product.create("Laptop", new BigDecimal("-10"), 5)
        );
    }



}