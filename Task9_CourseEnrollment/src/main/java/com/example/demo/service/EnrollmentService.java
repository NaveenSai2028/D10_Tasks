package com.example.demo.service;

import com.example.demo.DAO.EnrollmentDAO;
import com.example.demo.Model.EnrollmentEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class EnrollmentService {
    private final EnrollmentDAO dao;

    public EnrollmentService(EnrollmentDAO dao) {
        this.dao = dao;
    }

    public EnrollmentEntity enrollStudent(EnrollmentEntity enrollment) {
        if (dao.findDuplicate(enrollment.getEmail(), enrollment.getCourseName()).isPresent()) {
            throw new IllegalArgumentException("Student is already enrolled in " + enrollment.getCourseName());
        }
        if (enrollment.getAmountPaid() > enrollment.getCourseFee()) {
            throw new IllegalArgumentException("Amount paid cannot exceed course fee");
        }
        return dao.save(enrollment);
    }

    public List<EnrollmentEntity> getAllEnrollments() {
        return dao.findAll();
    }

    public EnrollmentEntity getEnrollmentById(int id) {
        return dao.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Enrollment not found with ID: " + id));
    }

    public EnrollmentEntity updateEnrollment(int id, EnrollmentEntity updated) {
        EnrollmentEntity existing = getEnrollmentById(id);
        Optional<EnrollmentEntity> duplicate = dao.findDuplicate(updated.getEmail(), updated.getCourseName());
        if (duplicate.isPresent() && duplicate.get().getId() != id) {
            throw new IllegalArgumentException("Student is already enrolled in " + updated.getCourseName());
        }
        if (updated.getAmountPaid() > updated.getCourseFee()) {
            throw new IllegalArgumentException("Amount paid cannot exceed course fee");
        }
        existing.setStudentName(updated.getStudentName());
        existing.setEmail(updated.getEmail());
        existing.setCourseName(updated.getCourseName());
        existing.setTrainerName(updated.getTrainerName());
        existing.setCourseFee(updated.getCourseFee());
        existing.setAmountPaid(updated.getAmountPaid());
        existing.setEnrollmentDate(updated.getEnrollmentDate());
        existing.setEnrollmentStatus(updated.getEnrollmentStatus());
        return dao.save(existing);
    }

    public void deleteEnrollment(int id) {
        getEnrollmentById(id);
        dao.deleteById(id);
    }

    public List<EnrollmentEntity> getByCourse(String courseName) {
        return dao.findByCourse(courseName);
    }

    public List<EnrollmentEntity> getByEmail(String email) {
        return dao.findByStudentEmail(email);
    }

    public List<EnrollmentEntity> getByStatus(String status) {
        return dao.findByStatus(status);
    }

    public List<EnrollmentEntity> getPendingFeeEnrollments() {
        return dao.findPendingFees();
    }
}
