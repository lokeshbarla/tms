package com.example.auth_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.auth_backend.entity.Otp;

public interface OtpRepository extends JpaRepository<Otp, Long> {
    Otp findByEmail(String email);
}
