package com.example.demo.service;

import com.example.demo.DAO.EmployeeDAO;
import com.example.demo.Model.EmployeeEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
    private final EmployeeDAO dao;

    public EmployeeService(EmployeeDAO dao) {
        this.dao = dao;
    }

    public EmployeeEntity addEmployee(EmployeeEntity emp) {
        if (emp.getSalary() <= 0) {
            throw new IllegalArgumentException("Salary must be greater than zero");
        }
        if (emp.getEmail() != null && dao.findByEmail(emp.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email already exists: " + emp.getEmail());
        }
        return dao.save(emp);
    }

    public List<EmployeeEntity> getAllEmployees() {
        return dao.findAll();
    }

    public EmployeeEntity getEmployeeById(int id) {
        return dao.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Employee not found with ID: " + id));
    }

    public EmployeeEntity updateEmployee(int id, EmployeeEntity updated) {
        if (updated.getSalary() <= 0) {
            throw new IllegalArgumentException("Salary must be greater than zero");
        }
        EmployeeEntity existing = getEmployeeById(id);
        if (updated.getEmail() != null) {
            Optional<EmployeeEntity> emailOwner = dao.findByEmail(updated.getEmail());
            if (emailOwner.isPresent() && emailOwner.get().getId() != id) {
                throw new IllegalArgumentException("Email already exists: " + updated.getEmail());
            }
        }
        existing.setEmployeeName(updated.getEmployeeName());
        existing.setEmail(updated.getEmail());
        existing.setPhoneNumber(updated.getPhoneNumber());
        existing.setDesignation(updated.getDesignation());
        existing.setDepartment(updated.getDepartment());
        existing.setSalary(updated.getSalary());
        existing.setJoiningDate(updated.getJoiningDate());
        existing.setEmploymentStatus(updated.getEmploymentStatus());
        return dao.save(existing);
    }

    public void deleteEmployee(int id) {
        getEmployeeById(id);
        dao.deleteById(id);
    }

    public List<EmployeeEntity> getByDepartment(String department) {
        return dao.findByDepartment(department);
    }

    public List<EmployeeEntity> getByDesignation(String designation) {
        return dao.findByDesignation(designation);
    }

    public List<EmployeeEntity> getBySalaryAbove(double amount) {
        return dao.findBySalaryAbove(amount);
    }
}
