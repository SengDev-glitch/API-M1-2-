package kh.edu.istad.restfulapim1.repository;

import kh.edu.istad.restfulapim1.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {


    @Query(
            nativeQuery = true,
            value = """
                    SELECT * FROM m1_products WHERE is_active = ?1 AND quantity > ?2
                    """
    )
    List<Product> findAvailableProductsUsingSQL(Boolean isAvailable, Integer quantity);



    //JPQL
    @Query(
            """
                    SELECT obj
                    FROM Product obj
                    WHERE obj.isActive = ?1 AND obj.quantity > ?2
                    """
    )

    List<Product> findByIsAvailableProductsUsingJPQL(Boolean isAvailable, Integer quantity);

}
