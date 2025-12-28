package com.example.auth_backend.controller;


import org.springframework.web.bind.annotation.*;

import com.example.auth_backend.dto.ShipperDto;
import com.example.auth_backend.service.ShipperService;

import java.util.List;

@RestController
@RequestMapping("/api/shippers")
@CrossOrigin(origins = "http://localhost:4200")
public class ShipperController {

    private final ShipperService service;

    public ShipperController(ShipperService service) {
        this.service = service;
    }

    @GetMapping
    public List<ShipperDto> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ShipperDto getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public ShipperDto add(@RequestBody ShipperDto dto) {
        return service.add(dto);
    }

    @PutMapping("/{id}")
    public ShipperDto update(@PathVariable Long id, @RequestBody ShipperDto dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
