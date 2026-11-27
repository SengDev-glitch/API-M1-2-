package kh.edu.istad.restfulapim1.repository;

import kh.edu.istad.restfulapim1.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}
