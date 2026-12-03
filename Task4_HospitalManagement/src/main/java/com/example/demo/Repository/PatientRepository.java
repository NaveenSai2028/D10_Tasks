package com.example.demo.Repository;

import com.example.demo.Model.PatientEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PatientRepository extends JpaRepository<PatientEntity, Integer> {
    List<PatientEntity> findByDoctorNameIgnoreCase(String doctorName);
    List<PatientEntity> findByDiseaseIgnoreCase(String disease);
    List<PatientEntity> findByPatientStatusIgnoreCase(String patientStatus);
    List<PatientEntity> findByAgeGreaterThan(int age);
}
