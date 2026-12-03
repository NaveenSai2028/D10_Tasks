package com.example.demo.Repository;

import com.example.demo.Model.EnrollmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.util.Optional;

public interface EnrollmentRepository extends JpaRepository<EnrollmentEntity, Integer> {
    Optional<EnrollmentEntity> findByEmailIgnoreCaseAndCourseNameIgnoreCase(String email, String courseName);
    List<EnrollmentEntity> findByCourseNameIgnoreCase(String courseName);
    List<EnrollmentEntity> findByEmailIgnoreCase(String email);
    List<EnrollmentEntity> findByEnrollmentStatusIgnoreCase(String enrollmentStatus);

    @Query("SELECT e FROM EnrollmentEntity e WHERE e.courseFee > e.amountPaid")
    List<EnrollmentEntity> findEnrollmentsWithPendingFees();
}
