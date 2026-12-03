package com.example.demo.service;

import com.example.demo.DAO.FoodOrderDAO;
import com.example.demo.Model.FoodOrderEntity;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class FoodOrderService {
    private final FoodOrderDAO dao;

    public FoodOrderService(FoodOrderDAO dao) {
        this.dao = dao;
    }

    public FoodOrderEntity placeOrder(FoodOrderEntity order) {
        if (order.getQuantity() <= 0 || order.getPrice() <= 0) {
            throw new IllegalArgumentException("Quantity and price must be greater than zero");
        }
        order.setTotalAmount(order.getQuantity() * order.getPrice());
        if (order.getOrderStatus() == null || order.getOrderStatus().isBlank()) {
            order.setOrderStatus("PENDING");
        }
        return dao.save(order);
    }

    public List<FoodOrderEntity> getAllOrders() {
        return dao.findAll();
    }

    public FoodOrderEntity getOrderById(int id) {
        return dao.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order not found with ID: " + id));
    }

    public FoodOrderEntity updateOrder(int id, FoodOrderEntity updated) {
        if (updated.getQuantity() <= 0 || updated.getPrice() <= 0) {
            throw new IllegalArgumentException("Quantity and price must be greater than zero");
        }
        FoodOrderEntity existing = getOrderById(id);
        existing.setCustomerName(updated.getCustomerName());
        existing.setPhoneNumber(updated.getPhoneNumber());
        existing.setFoodName(updated.getFoodName());
        existing.setQuantity(updated.getQuantity());
        existing.setPrice(updated.getPrice());
        existing.setTotalAmount(updated.getQuantity() * updated.getPrice());
        existing.setOrderStatus(updated.getOrderStatus());
        existing.setOrderDate(updated.getOrderDate());
        return dao.save(existing);
    }

    public void deleteOrder(int id) {
        getOrderById(id);
        dao.deleteById(id);
    }

    public List<FoodOrderEntity> getByCustomer(String name) {
        return dao.findByCustomer(name);
    }

    public List<FoodOrderEntity> getByStatus(String status) {
        return dao.findByStatus(status);
    }

    public List<FoodOrderEntity> getByDate(LocalDate date) {
        return dao.findByDate(date);
    }
}
