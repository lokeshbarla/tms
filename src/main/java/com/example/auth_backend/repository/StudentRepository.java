package com.example.auth_backend.repository;




import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.auth_backend.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

}
