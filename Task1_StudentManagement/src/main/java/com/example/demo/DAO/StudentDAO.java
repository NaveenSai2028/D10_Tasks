package com.example.demo.DAO;

import com.example.demo.Model.StudentEntity;
import com.example.demo.Repository.StudentRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public class StudentDAO {
    private final StudentRepository repository;

    public StudentDAO(StudentRepository repository) {
        this.repository = repository;
    }

    public StudentEntity saveStudent(StudentEntity student) {
        return repository.save(student);
    }

    public List<StudentEntity> getAllStudents() {
        return repository.findAll();
    }

    public Optional<StudentEntity> getStudentById(int id) {
        return repository.findById(id);
    }

    public Optional<StudentEntity> getStudentByEmail(String email) {
        return repository.findByEmail(email);
    }

    public List<StudentEntity> getStudentsByDepartment(String department) {
        return repository.findByDepartmentIgnoreCase(department);
    }

    public List<StudentEntity> getStudentsByFeeStatus(String status) {
        return repository.findByFeeStatusIgnoreCase(status);
    }

    public void deleteStudentById(int id) {
        repository.deleteById(id);
    }
}
