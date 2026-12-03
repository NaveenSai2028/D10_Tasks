package com.example.demo.Controller;

import com.example.demo.Model.VehicleServiceEntity;
import com.example.demo.service.VehicleServiceManager;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/vehicle-services")
public class VehicleServiceController {
    private final VehicleServiceManager service;

    public VehicleServiceController(VehicleServiceManager service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> register(@RequestBody VehicleServiceEntity entity) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(service.registerService(entity));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public List<VehicleServiceEntity> getAll() {
        return service.getAllServices();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        try {
            return ResponseEntity.ok(service.getServiceById(id));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable int id, @RequestBody VehicleServiceEntity entity) {
        try {
            return ResponseEntity.ok(service.updateService(id, entity));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable int id) {
        try {
            service.deleteService(id);
            return ResponseEntity.ok("Service record deleted successfully");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @GetMapping("/vehicle/{number}")
    public List<VehicleServiceEntity> getByVehicle(@PathVariable String number) {
        return service.getByVehicle(number);
    }

    @GetMapping("/status/{status}")
    public List<VehicleServiceEntity> getByStatus(@PathVariable String status) {
        return service.getByStatus(status);
    }

    @GetMapping("/customer/{name}")
    public List<VehicleServiceEntity> getByCustomer(@PathVariable String name) {
        return service.getByCustomer(name);
    }
}
