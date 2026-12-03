package com.example.demo.Repository;

import com.example.demo.Model.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<StudentEntity, Integer> {
    Optional<StudentEntity> findByEmail(String email);
    List<StudentEntity> findByDepartmentIgnoreCase(String department);
    List<StudentEntity> findByFeeStatusIgnoreCase(String feeStatus);
}
