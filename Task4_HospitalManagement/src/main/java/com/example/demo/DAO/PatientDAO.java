package com.example.demo.DAO;

import com.example.demo.Model.PatientEntity;
import com.example.demo.Repository.PatientRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public class PatientDAO {
    private final PatientRepository repository;

    public PatientDAO(PatientRepository repository) {
        this.repository = repository;
    }

    public PatientEntity save(PatientEntity patient) {
        return repository.save(patient);
    }

    public List<PatientEntity> findAll() {
        return repository.findAll();
    }

    public Optional<PatientEntity> findById(int id) {
        return repository.findById(id);
    }

    public void deleteById(int id) {
        repository.deleteById(id);
    }

    public List<PatientEntity> findByDoctor(String doctorName) {
        return repository.findByDoctorNameIgnoreCase(doctorName);
    }

    public List<PatientEntity> findByDisease(String disease) {
        return repository.findByDiseaseIgnoreCase(disease);
    }

    public List<PatientEntity> findByStatus(String status) {
        return repository.findByPatientStatusIgnoreCase(status);
    }

    public List<PatientEntity> findByAgeAbove(int age) {
        return repository.findByAgeGreaterThan(age);
    }
}
