package com.example.demo.Controller;

import com.example.demo.Model.ProductEntity;
import com.example.demo.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> add(@RequestBody ProductEntity product) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(service.addProduct(product));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public List<ProductEntity> getAll() {
        return service.getAllProducts();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        try {
            return ResponseEntity.ok(service.getProductById(id));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable int id, @RequestBody ProductEntity product) {
        try {
            return ResponseEntity.ok(service.updateProduct(id, product));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable int id) {
        try {
            service.deleteProduct(id);
            return ResponseEntity.ok("Product deleted successfully");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @GetMapping("/category/{category}")
    public List<ProductEntity> getByCategory(@PathVariable String category) {
        return service.getByCategory(category);
    }

    @GetMapping("/brand/{brand}")
    public List<ProductEntity> getByBrand(@PathVariable String brand) {
        return service.getByBrand(brand);
    }

    @GetMapping("/low-stock/{quantity}")
    public List<ProductEntity> getLowStock(@PathVariable int quantity) {
        return service.getLowStock(quantity);
    }

    @GetMapping("/available")
    public List<ProductEntity> getAvailable() {
        return service.getAvailableProducts();
    }
}
