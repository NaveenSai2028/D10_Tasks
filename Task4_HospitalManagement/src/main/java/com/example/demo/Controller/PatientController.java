package com.example.demo.Controller;

import com.example.demo.Model.PatientEntity;
import com.example.demo.service.PatientService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {
    private final PatientService service;

    public PatientController(PatientService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> register(@RequestBody PatientEntity patient) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(service.registerPatient(patient));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public List<PatientEntity> getAll() {
        return service.getAllPatients();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        try {
            return ResponseEntity.ok(service.getPatientById(id));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable int id, @RequestBody PatientEntity patient) {
        try {
            return ResponseEntity.ok(service.updatePatient(id, patient));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable int id) {
        try {
            service.deletePatient(id);
            return ResponseEntity.ok("Patient record deleted successfully");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @GetMapping("/doctor/{doctorName}")
    public List<PatientEntity> getByDoctor(@PathVariable String doctorName) {
        return service.getByDoctor(doctorName);
    }

    @GetMapping("/disease/{disease}")
    public List<PatientEntity> getByDisease(@PathVariable String disease) {
        return service.getByDisease(disease);
    }

    @GetMapping("/status/{status}")
    public List<PatientEntity> getByStatus(@PathVariable String status) {
        return service.getByStatus(status);
    }

    @GetMapping("/age/above/{age}")
    public List<PatientEntity> getByAgeAbove(@PathVariable int age) {
        return service.getByAgeAbove(age);
    }
}
