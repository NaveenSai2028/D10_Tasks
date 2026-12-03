package com.example.demo.service;

import com.example.demo.DAO.VehicleServiceDAO;
import com.example.demo.Model.VehicleServiceEntity;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VehicleServiceManager {
    private final VehicleServiceDAO dao;

    public VehicleServiceManager(VehicleServiceDAO dao) {
        this.dao = dao;
    }

    public VehicleServiceEntity registerService(VehicleServiceEntity service) {
        if (service.getServiceCharge() < 0) {
            throw new IllegalArgumentException("Service charge cannot be negative");
        }
        if (service.getServiceStatus() == null || service.getServiceStatus().isBlank()) {
            service.setServiceStatus("PENDING");
        }
        return dao.save(service);
    }

    public List<VehicleServiceEntity> getAllServices() {
        return dao.findAll();
    }

    public VehicleServiceEntity getServiceById(int id) {
        return dao.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Service record not found with ID: " + id));
    }

    public VehicleServiceEntity updateService(int id, VehicleServiceEntity updated) {
        if (updated.getServiceCharge() < 0) {
            throw new IllegalArgumentException("Service charge cannot be negative");
        }
        VehicleServiceEntity existing = getServiceById(id);
        existing.setCustomerName(updated.getCustomerName());
        existing.setPhoneNumber(updated.getPhoneNumber());
        existing.setVehicleNumber(updated.getVehicleNumber());
        existing.setVehicleModel(updated.getVehicleModel());
        existing.setServiceType(updated.getServiceType());
        existing.setServiceCharge(updated.getServiceCharge());
        existing.setServiceDate(updated.getServiceDate());
        existing.setServiceStatus(updated.getServiceStatus());
        return dao.save(existing);
    }

    public void deleteService(int id) {
        getServiceById(id);
        dao.deleteById(id);
    }

    public List<VehicleServiceEntity> getByVehicle(String number) {
        return dao.findByVehicle(number);
    }

    public List<VehicleServiceEntity> getByStatus(String status) {
        return dao.findByStatus(status);
    }

    public List<VehicleServiceEntity> getByCustomer(String name) {
        return dao.findByCustomer(name);
    }
}
