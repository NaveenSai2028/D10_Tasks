package com.example.demo.Repository;

import com.example.demo.Model.FoodOrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface FoodOrderRepository extends JpaRepository<FoodOrderEntity, Integer> {
    List<FoodOrderEntity> findByCustomerNameIgnoreCase(String customerName);
    List<FoodOrderEntity> findByOrderStatusIgnoreCase(String orderStatus);
    List<FoodOrderEntity> findByOrderDate(LocalDate orderDate);
}
