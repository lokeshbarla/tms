package com.example.auth_backend.repository;




import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.auth_backend.entity.Shipper;

@Repository
public interface ShipperRepository extends JpaRepository<Shipper, Long> {
}

