package kh.edu.istad.restfulapim1.repository;


import kh.edu.istad.restfulapim1.model.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class ProductRepositoryTest {
    @Autowired
    private ProductRepository productRepository;

    @Test
    void testFindAvailableProductsUsingSQL() {
        List<Product> products = productRepository.findAvailableProductsUsingSQL(true, 0);
        products.forEach(product -> {
            IO.println("Found product: " + product.getCode() + " - " + product.getName());
        });
    }
    @Test
    void testFindAvailableProductsUsingJPQL() {
        List<Product> products = productRepository.findByIsAvailableProductsUsingJPQL(true, 0);
        products.forEach(product -> {
            IO.println("Found product: " + product.getCode() + " - " + product.getName());
        });
    }

}
