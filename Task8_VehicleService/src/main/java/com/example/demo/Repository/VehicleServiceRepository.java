package com.example.demo.Repository;

import com.example.demo.Model.VehicleServiceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface VehicleServiceRepository extends JpaRepository<VehicleServiceEntity, Integer> {
    List<VehicleServiceEntity> findByVehicleNumberIgnoreCase(String vehicleNumber);
    List<VehicleServiceEntity> findByServiceStatusIgnoreCase(String serviceStatus);
    List<VehicleServiceEntity> findByCustomerNameIgnoreCase(String customerName);
}
