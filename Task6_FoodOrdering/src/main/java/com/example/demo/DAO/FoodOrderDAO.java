package com.example.demo.DAO;

import com.example.demo.Model.FoodOrderEntity;
import com.example.demo.Repository.FoodOrderRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public class FoodOrderDAO {
    private final FoodOrderRepository repository;

    public FoodOrderDAO(FoodOrderRepository repository) {
        this.repository = repository;
    }

    public FoodOrderEntity save(FoodOrderEntity order) {
        return repository.save(order);
    }

    public List<FoodOrderEntity> findAll() {
        return repository.findAll();
    }

    public Optional<FoodOrderEntity> findById(int id) {
        return repository.findById(id);
    }

    public void deleteById(int id) {
        repository.deleteById(id);
    }

    public List<FoodOrderEntity> findByCustomer(String name) {
        return repository.findByCustomerNameIgnoreCase(name);
    }

    public List<FoodOrderEntity> findByStatus(String status) {
        return repository.findByOrderStatusIgnoreCase(status);
    }

    public List<FoodOrderEntity> findByDate(LocalDate date) {
        return repository.findByOrderDate(date);
    }
}
