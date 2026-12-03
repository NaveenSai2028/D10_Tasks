package com.example.demo.Repository;

import com.example.demo.Model.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<ProductEntity, Integer> {
    List<ProductEntity> findByCategoryIgnoreCase(String category);
    List<ProductEntity> findByBrandIgnoreCase(String brand);
    List<ProductEntity> findByQuantityLessThan(int quantity);
    List<ProductEntity> findByAvailabilityTrue();
}
