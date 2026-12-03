package com.example.demo.service;

import com.example.demo.DAO.ProductDAO;
import com.example.demo.Model.ProductEntity;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {
    private final ProductDAO dao;

    public ProductService(ProductDAO dao) {
        this.dao = dao;
    }

    public ProductEntity addProduct(ProductEntity product) {
        if (product.getPrice() <= 0 || product.getQuantity() < 0) {
            throw new IllegalArgumentException("Price must be > 0 and quantity must be >= 0");
        }
        product.setAvailability(product.getQuantity() > 0);
        return dao.save(product);
    }

    public List<ProductEntity> getAllProducts() {
        return dao.findAll();
    }

    public ProductEntity getProductById(int id) {
        return dao.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product not found with ID: " + id));
    }

    public ProductEntity updateProduct(int id, ProductEntity updated) {
        if (updated.getPrice() <= 0 || updated.getQuantity() < 0) {
            throw new IllegalArgumentException("Price must be > 0 and quantity must be >= 0");
        }
        ProductEntity existing = getProductById(id);
        existing.setProductName(updated.getProductName());
        existing.setCategory(updated.getCategory());
        existing.setBrand(updated.getBrand());
        existing.setPrice(updated.getPrice());
        existing.setQuantity(updated.getQuantity());
        existing.setSupplierName(updated.getSupplierName());
        existing.setAvailability(updated.getQuantity() > 0);
        return dao.save(existing);
    }

    public void deleteProduct(int id) {
        getProductById(id);
        dao.deleteById(id);
    }

    public List<ProductEntity> getByCategory(String category) {
        return dao.findByCategory(category);
    }

    public List<ProductEntity> getByBrand(String brand) {
        return dao.findByBrand(brand);
    }

    public List<ProductEntity> getLowStock(int quantity) {
        return dao.findLowStock(quantity);
    }

    public List<ProductEntity> getAvailableProducts() {
        return dao.findAvailable();
    }
}
