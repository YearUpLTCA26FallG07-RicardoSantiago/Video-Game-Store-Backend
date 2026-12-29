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
    public void search_shouldReturn_productsaboveMinimumPrice(){

        //arrange
        int expected = 6;
        BigDecimal minPrice = new BigDecimal("79.99");


        // act
        List<Product> actual = productService.search(null,minPrice,null, null);


        //assert
        assertEquals(expected, actual.size());
    }
}
