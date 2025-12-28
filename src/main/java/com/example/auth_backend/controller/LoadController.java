package com.example.auth_backend.controller;



import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.auth_backend.dto.LoadDto;
import com.example.auth_backend.service.LoadService;



@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/loads")
public class LoadController {

    private final LoadService service;

    public LoadController(LoadService service) {
        this.service = service;
    }

    @PostMapping
    public LoadDto create(@RequestBody LoadDto dto) {
        return service.save(dto);
    }

    @GetMapping
    public List<LoadDto> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public LoadDto getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public LoadDto update(@PathVariable Long id, @RequestBody LoadDto dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
