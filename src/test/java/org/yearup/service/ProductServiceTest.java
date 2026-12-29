package org.yearup.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.jdbc.Sql;
import org.yearup.models.Product;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
@Import(ProductService.class)
@Sql(scripts = "classpath:test-insert-data.sql",
        executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
public class ProductServiceTest {

    @Autowired
    private ProductService productService;
    @Test
    public void search_shouldChange_productStock(){

        //arrange
        int productId = 1;
        int expected = 75;

        Product existing = productService.getById(productId);
        Product updated = new Product();

        updated.setStock(expected);

        // act

        updated.setName(existing.getName());
        updated.setCategoryId(existing.getCategoryId());
        updated.setFeatured(existing.isFeatured());
        updated.setPrice(existing.getPrice());
        updated.setSubCategory(existing.getSubCategory());
        updated.setDescription(existing.getDescription());
        updated.setImageUrl(existing.getImageUrl());

        Product actual = productService.update(productId, updated);


        //assert
        assertEquals(expected, actual.getStock());
    }
}
