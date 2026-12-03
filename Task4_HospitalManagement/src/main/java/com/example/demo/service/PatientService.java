package com.example.demo.service;

import com.example.demo.DAO.PatientDAO;
import com.example.demo.Model.PatientEntity;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PatientService {
    private final PatientDAO dao;

    public PatientService(PatientDAO dao) {
        this.dao = dao;
    }

    public PatientEntity registerPatient(PatientEntity patient) {
        if (patient.getPatientName() == null || patient.getPatientName().isBlank()) {
            throw new IllegalArgumentException("Patient name is required");
        }
        if (patient.getAge() <= 0 || patient.getAge() > 130) {
            throw new IllegalArgumentException("Valid patient age is required");
        }
        return dao.save(patient);
    }

    public List<PatientEntity> getAllPatients() {
        return dao.findAll();
    }

    public PatientEntity getPatientById(int id) {
        return dao.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Patient not found with ID: " + id));
    }

    public PatientEntity updatePatient(int id, PatientEntity updated) {
        if (updated.getPatientName() == null || updated.getPatientName().isBlank()) {
            throw new IllegalArgumentException("Patient name is required");
        }
        if (updated.getAge() <= 0 || updated.getAge() > 130) {
            throw new IllegalArgumentException("Valid patient age is required");
        }
        PatientEntity existing = getPatientById(id);
        existing.setPatientName(updated.getPatientName());
        existing.setAge(updated.getAge());
        existing.setGender(updated.getGender());
        existing.setPhoneNumber(updated.getPhoneNumber());
        existing.setDisease(updated.getDisease());
        existing.setDoctorName(updated.getDoctorName());
        existing.setAdmissionDate(updated.getAdmissionDate());
        existing.setRoomNumber(updated.getRoomNumber());
        existing.setPatientStatus(updated.getPatientStatus());
        return dao.save(existing);
    }

    public void deletePatient(int id) {
        getPatientById(id);
        dao.deleteById(id);
    }

    public List<PatientEntity> getByDoctor(String doctorName) {
        return dao.findByDoctor(doctorName);
    }

    public List<PatientEntity> getByDisease(String disease) {
        return dao.findByDisease(disease);
    }

    public List<PatientEntity> getByStatus(String status) {
        return dao.findByStatus(status);
    }

    public List<PatientEntity> getByAgeAbove(int age) {
        return dao.findByAgeAbove(age);
    }
}
