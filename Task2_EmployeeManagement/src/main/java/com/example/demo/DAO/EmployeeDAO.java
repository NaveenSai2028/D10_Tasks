package com.example.demo.DAO;

import com.example.demo.Model.EmployeeEntity;
import com.example.demo.Repository.EmployeeRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public class EmployeeDAO {
    private final EmployeeRepository repository;

    public EmployeeDAO(EmployeeRepository repository) {
        this.repository = repository;
    }

    public EmployeeEntity save(EmployeeEntity employee) {
        return repository.save(employee);
    }

    public List<EmployeeEntity> findAll() {
        return repository.findAll();
    }

    public Optional<EmployeeEntity> findById(int id) {
        return repository.findById(id);
    }

    public Optional<EmployeeEntity> findByEmail(String email) {
        return repository.findByEmail(email);
    }

    public void deleteById(int id) {
        repository.deleteById(id);
    }

    public List<EmployeeEntity> findByDepartment(String department) {
        return repository.findByDepartmentIgnoreCase(department);
    }

    public List<EmployeeEntity> findByDesignation(String designation) {
        return repository.findByDesignationIgnoreCase(designation);
    }

    public List<EmployeeEntity> findBySalaryAbove(double amount) {
        return repository.findBySalaryGreaterThan(amount);
    }
}
