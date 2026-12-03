package com.example.demo.DAO;

import com.example.demo.Model.ProductEntity;
import com.example.demo.Repository.ProductRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public class ProductDAO {
    private final ProductRepository repository;

    public ProductDAO(ProductRepository repository) {
        this.repository = repository;
    }

    public ProductEntity save(ProductEntity product) {
        return repository.save(product);
    }

    public List<ProductEntity> findAll() {
        return repository.findAll();
    }

    public Optional<ProductEntity> findById(int id) {
        return repository.findById(id);
    }

    public void deleteById(int id) {
        repository.deleteById(id);
    }

    public List<ProductEntity> findByCategory(String category) {
        return repository.findByCategoryIgnoreCase(category);
    }

    public List<ProductEntity> findByBrand(String brand) {
        return repository.findByBrandIgnoreCase(brand);
    }

    public List<ProductEntity> findLowStock(int quantity) {
        return repository.findByQuantityLessThan(quantity);
    }

    public List<ProductEntity> findAvailable() {
        return repository.findByAvailabilityTrue();
    }
}
