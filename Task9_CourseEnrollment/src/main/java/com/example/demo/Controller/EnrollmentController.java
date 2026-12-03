package com.example.demo.Controller;

import com.example.demo.Model.EnrollmentEntity;
import com.example.demo.service.EnrollmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {
    private final EnrollmentService service;

    public EnrollmentController(EnrollmentService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> enroll(@RequestBody EnrollmentEntity enrollment) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(service.enrollStudent(enrollment));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public List<EnrollmentEntity> getAll() {
        return service.getAllEnrollments();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        try {
            return ResponseEntity.ok(service.getEnrollmentById(id));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable int id, @RequestBody EnrollmentEntity enrollment) {
        try {
            return ResponseEntity.ok(service.updateEnrollment(id, enrollment));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable int id) {
        try {
            service.deleteEnrollment(id);
            return ResponseEntity.ok("Enrollment deleted successfully");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @GetMapping("/course/{courseName}")
    public List<EnrollmentEntity> getByCourse(@PathVariable String courseName) {
        return service.getByCourse(courseName);
    }

    @GetMapping("/student/{email}")
    public List<EnrollmentEntity> getByEmail(@PathVariable String email) {
        return service.getByEmail(email);
    }

    @GetMapping("/status/{status}")
    public List<EnrollmentEntity> getByStatus(@PathVariable String status) {
        return service.getByStatus(status);
    }

    @GetMapping("/pending-fees")
    public List<EnrollmentEntity> getPendingFees() {
        return service.getPendingFeeEnrollments();
    }
}
