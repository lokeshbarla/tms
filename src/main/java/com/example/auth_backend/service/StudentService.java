package com.example.auth_backend.service;


import org.springframework.stereotype.Service;

import com.example.auth_backend.dto.StudentDto;
import com.example.auth_backend.entity.Student;
import com.example.auth_backend.repository.StudentRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    // Map entity → DTO
    private StudentDto mapToDto(Student student) {
        return new StudentDto(student.getId(), student.getName(), student.getEmail(), student.getPhone());
    }

    // Map DTO → entity
    private Student mapToEntity(StudentDto dto) {
        Student student = new Student();
        student.setId(dto.getId());
        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        student.setPhone(dto.getPhone());
        return student;
    }

    public List<StudentDto> getAllStudents() {
        return repo.findAll().stream().map(this::mapToDto).collect(Collectors.toList());
    }

    public StudentDto getStudentById(Long id) {
        Student student = repo.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
        return mapToDto(student);
    }

    public StudentDto addStudent(StudentDto dto) {
        Student student = mapToEntity(dto);
        Student saved = repo.save(student);
        return mapToDto(saved);
    }

    public StudentDto updateStudent(Long id, StudentDto dto) {
        Student student = repo.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        student.setPhone(dto.getPhone());
        return mapToDto(repo.save(student));
    }

    public void deleteStudent(Long id) {
        repo.deleteById(id);
    }
}
