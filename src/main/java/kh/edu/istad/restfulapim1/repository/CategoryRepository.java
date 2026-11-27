package kh.edu.istad.restfulapim1.repository;

import kh.edu.istad.restfulapim1.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;


public interface CategoryRepository extends JpaRepository<Category, Integer> {
}
