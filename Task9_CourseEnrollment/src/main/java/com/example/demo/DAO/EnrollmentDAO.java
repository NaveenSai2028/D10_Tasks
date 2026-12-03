package com.example.demo.DAO;

import com.example.demo.Model.EnrollmentEntity;
import com.example.demo.Repository.EnrollmentRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public class EnrollmentDAO {
    private final EnrollmentRepository repository;

    public EnrollmentDAO(EnrollmentRepository repository) {
        this.repository = repository;
    }

    public EnrollmentEntity save(EnrollmentEntity entity) {
        return repository.save(entity);
    }

    public List<EnrollmentEntity> findAll() {
        return repository.findAll();
    }

    public Optional<EnrollmentEntity> findById(int id) {
        return repository.findById(id);
    }

    public void deleteById(int id) {
        repository.deleteById(id);
    }

    public Optional<EnrollmentEntity> findDuplicate(String email, String courseName) {
        return repository.findByEmailIgnoreCaseAndCourseNameIgnoreCase(email, courseName);
    }

    public List<EnrollmentEntity> findByCourse(String courseName) {
        return repository.findByCourseNameIgnoreCase(courseName);
    }

    public List<EnrollmentEntity> findByStudentEmail(String email) {
        return repository.findByEmailIgnoreCase(email);
    }

    public List<EnrollmentEntity> findByStatus(String status) {
        return repository.findByEnrollmentStatusIgnoreCase(status);
    }

    public List<EnrollmentEntity> findPendingFees() {
        return repository.findEnrollmentsWithPendingFees();
    }
}
