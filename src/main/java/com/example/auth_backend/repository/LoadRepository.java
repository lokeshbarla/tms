package com.example.auth_backend.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.example.auth_backend.entity.Load;


public interface LoadRepository extends JpaRepository<Load, Long> {
}
