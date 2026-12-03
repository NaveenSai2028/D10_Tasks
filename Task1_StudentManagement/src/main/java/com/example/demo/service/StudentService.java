package com.example.demo.service;

import com.example.demo.DAO.StudentDAO;
import com.example.demo.Model.StudentEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    private final StudentDAO dao;

    public StudentService(StudentDAO dao) {
        this.dao = dao;
    }

    public StudentEntity addStudent(StudentEntity student) {
        if (dao.getStudentByEmail(student.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email already exists: " + student.getEmail());
        }
        return dao.saveStudent(student);
    }

    public List<StudentEntity> getAllStudents() {
        return dao.getAllStudents();
    }

    public StudentEntity getStudentById(int id) {
        return dao.getStudentById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with ID: " + id));
    }

    public StudentEntity updateStudent(int id, StudentEntity updated) {
        StudentEntity existing = getStudentById(id);
        Optional<StudentEntity> emailOwner = dao.getStudentByEmail(updated.getEmail());
        if (emailOwner.isPresent() && emailOwner.get().getId() != id) {
            throw new IllegalArgumentException("Email already in use: " + updated.getEmail());
        }
        existing.setStudentName(updated.getStudentName());
        existing.setEmail(updated.getEmail());
        existing.setPhoneNumber(updated.getPhoneNumber());
        existing.setDepartment(updated.getDepartment());
        existing.setYear(updated.getYear());
        existing.setAdmissionDate(updated.getAdmissionDate());
        existing.setFeeStatus(updated.getFeeStatus());
        return dao.saveStudent(existing);
    }

    public void deleteStudent(int id) {
        getStudentById(id);
        dao.deleteStudentById(id);
    }

    public List<StudentEntity> getByDepartment(String department) {
        return dao.getStudentsByDepartment(department);
    }

    public List<StudentEntity> getByFeeStatus(String status) {
        return dao.getStudentsByFeeStatus(status);
    }
}
