package kh.edu.istad.ecommerce.repository;

import kh.edu.istad.ecommerce.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    // SQL or Native Query
    @Query(
            nativeQuery = true,
            value = """
                SELECT *
                FROM m1_products
                WHERE is_available = ?1 AND quantity > ?2
            """
    )
    List<Product> findAvailableProductsUsingSQL(Boolean isAvailable, Integer quantity);

    // JPQL
    @Query("""
        SELECT obj
        FROM Product obj
        WHERE obj.isAvailable = :isAvailable AND obj.quantity > :quantity
        """)
    List<Product> findAvailableProductsUsingJPQL(Boolean isAvailable, Integer quantity);


}
