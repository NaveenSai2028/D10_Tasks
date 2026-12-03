package com.example.demo.DAO;

import com.example.demo.Model.VehicleServiceEntity;
import com.example.demo.Repository.VehicleServiceRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public class VehicleServiceDAO {
    private final VehicleServiceRepository repository;

    public VehicleServiceDAO(VehicleServiceRepository repository) {
        this.repository = repository;
    }

    public VehicleServiceEntity save(VehicleServiceEntity entity) {
        return repository.save(entity);
    }

    public List<VehicleServiceEntity> findAll() {
        return repository.findAll();
    }

    public Optional<VehicleServiceEntity> findById(int id) {
        return repository.findById(id);
    }

    public void deleteById(int id) {
        repository.deleteById(id);
    }

    public List<VehicleServiceEntity> findByVehicle(String number) {
        return repository.findByVehicleNumberIgnoreCase(number);
    }

    public List<VehicleServiceEntity> findByStatus(String status) {
        return repository.findByServiceStatusIgnoreCase(status);
    }

    public List<VehicleServiceEntity> findByCustomer(String name) {
        return repository.findByCustomerNameIgnoreCase(name);
    }
}
