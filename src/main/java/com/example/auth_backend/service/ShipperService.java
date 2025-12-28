package com.example.auth_backend.service;


import org.springframework.stereotype.Service;

import com.example.auth_backend.dto.ShipperDto;
import com.example.auth_backend.entity.Shipper;
import com.example.auth_backend.repository.ShipperRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ShipperService {

    private final ShipperRepository repository;

    public ShipperService(ShipperRepository repository) {
        this.repository = repository;
    }

    private ShipperDto mapToDto(Shipper shipper) {
        return new ShipperDto(
                shipper.getId(),
                shipper.getCompanyName(),
                shipper.getContactPerson(),
                shipper.getEmail(),
                shipper.getPhone()
        );
    }

    private Shipper mapToEntity(ShipperDto dto) {
        Shipper shipper = new Shipper();
        shipper.setId(dto.getId());
        shipper.setCompanyName(dto.getCompanyName());
        shipper.setContactPerson(dto.getContactPerson());
        shipper.setEmail(dto.getEmail());
        shipper.setPhone(dto.getPhone());
        return shipper;
    }

    public List<ShipperDto> getAll() {
        return repository.findAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public ShipperDto getById(Long id) {
        Shipper shipper = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Shipper not found"));
        return mapToDto(shipper);
    }

    public ShipperDto add(ShipperDto dto) {
        Shipper saved = repository.save(mapToEntity(dto));
        return mapToDto(saved);
    }

    public ShipperDto update(Long id, ShipperDto dto) {
        Shipper shipper = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Shipper not found"));

        shipper.setCompanyName(dto.getCompanyName());
        shipper.setContactPerson(dto.getContactPerson());
        shipper.setEmail(dto.getEmail());
        shipper.setPhone(dto.getPhone());

        return mapToDto(repository.save(shipper));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
