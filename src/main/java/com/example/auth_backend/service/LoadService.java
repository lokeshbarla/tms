package com.example.auth_backend.service;



import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.auth_backend.dto.LoadDto;
import com.example.auth_backend.entity.Load;
import com.example.auth_backend.repository.LoadRepository;



@Service
public class LoadService {

    private final LoadRepository repository;

    public LoadService(LoadRepository repository) {
        this.repository = repository;
    }

    private LoadDto toDTO(Load load) {
        LoadDto dto = new LoadDto();
        dto.setId(load.getId());
        dto.setLoadName(load.getLoadName());
        dto.setOrigin(load.getOrigin());
        dto.setDestination(load.getDestination());
        dto.setWeight(load.getWeight());
        dto.setStatus(load.getStatus());
        return dto;
    }

    private Load toEntity(LoadDto dto) {
        Load load = new Load();
        load.setLoadName(dto.getLoadName());
        load.setOrigin(dto.getOrigin());
        load.setDestination(dto.getDestination());
        load.setWeight(dto.getWeight());
        load.setStatus(dto.getStatus());
        return load;
    }

    public LoadDto save(LoadDto dto) {
        return toDTO(repository.save(toEntity(dto)));
    }

    public List<LoadDto> getAll() {
        return repository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public LoadDto getById(Long id) {
        return toDTO(repository.findById(id).orElseThrow());
    }

    public LoadDto update(Long id, LoadDto dto) {
        Load load = repository.findById(id).orElseThrow();
        load.setLoadName(dto.getLoadName());
        load.setOrigin(dto.getOrigin());
        load.setDestination(dto.getDestination());
        load.setWeight(dto.getWeight());
        load.setStatus(dto.getStatus());
        return toDTO(repository.save(load));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}

