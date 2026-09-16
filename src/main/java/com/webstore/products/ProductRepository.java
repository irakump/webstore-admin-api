package com.webstore.products;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {
    List<Product> findByCategoryId(Integer categoryId);
    List<Product> findBySupplierId(Integer supplierId);
    List<Product> findByStockQuantityLessThan(Integer stockQuantity);
    List<Product> findByStockQuantityGreaterThan(Integer stockQuantity);
}
