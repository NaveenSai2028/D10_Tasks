package com.example.demo.Repository;

import com.example.demo.Model.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Integer> {
    Optional<EmployeeEntity> findByEmail(String email);
    List<EmployeeEntity> findByDepartmentIgnoreCase(String department);
    List<EmployeeEntity> findByDesignationIgnoreCase(String designation);
    List<EmployeeEntity> findBySalaryGreaterThan(double amount);
}
