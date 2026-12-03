package com.example.demo.Controller;

import com.example.demo.Model.EmployeeEntity;
import com.example.demo.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> addEmployee(@RequestBody EmployeeEntity emp) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(service.addEmployee(emp));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public List<EmployeeEntity> getAll() {
        return service.getAllEmployees();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        try {
            return ResponseEntity.ok(service.getEmployeeById(id));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable int id, @RequestBody EmployeeEntity emp) {
        try {
            return ResponseEntity.ok(service.updateEmployee(id, emp));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable int id) {
        try {
            service.deleteEmployee(id);
            return ResponseEntity.ok("Employee deleted successfully");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @GetMapping("/department/{department}")
    public List<EmployeeEntity> getByDepartment(@PathVariable String department) {
        return service.getByDepartment(department);
    }

    @GetMapping("/designation/{designation}")
    public List<EmployeeEntity> getByDesignation(@PathVariable String designation) {
        return service.getByDesignation(designation);
    }

    @GetMapping("/salary/above/{amount}")
    public List<EmployeeEntity> getBySalaryAbove(@PathVariable double amount) {
        return service.getBySalaryAbove(amount);
    }
}
