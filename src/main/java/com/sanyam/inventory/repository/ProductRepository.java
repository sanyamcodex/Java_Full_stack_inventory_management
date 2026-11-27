package com.sanyam.inventory.repository;
import com.sanyam.inventory.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ProductRepository extends JpaRepository<Product,Long> {
 List<Product> findByNameContainingIgnoreCaseOrCategoryContainingIgnoreCaseOrSkuContainingIgnoreCase(String name,String category,String sku);
 List<Product> findByQuantityLessThanEqual(int reorderLevel);
}
