package com.carcel.api.service;

import com.carcel.api.dto.*;
import com.carcel.api.exception.ResourceNotFoundException;
import com.carcel.api.model.Pabellon;
import com.carcel.api.repository.PabellonRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PabellonServiceImpl implements PabellonService {
    private final PabellonRepository repository;
    public PabellonServiceImpl(PabellonRepository repository) { this.repository = repository; }

    public List<PabellonResponseDTO> obtenerTodos() {
        return repository.findAll().stream().map(this::toDto).toList();
    }
    public PabellonResponseDTO obtenerPorId(Long id) {
        return toDto(find(id));
    }
    public PabellonResponseDTO crear(PabellonRequestDTO dto) {
        Pabellon p = new Pabellon(dto.getNombre(), dto.getCapacidad(), dto.getTipo());
        return toDto(repository.save(p));
    }
    public PabellonResponseDTO actualizar(Long id, PabellonRequestDTO dto) {
        Pabellon p = find(id);
        p.setNombre(dto.getNombre()); p.setCapacidad(dto.getCapacidad()); p.setTipo(dto.getTipo());
        return toDto(repository.save(p));
    }
    public void eliminar(Long id) { repository.delete(find(id)); }

    private Pabellon find(Long id) {
        return repository.findById(id).orElseThrow(() ->
            new ResourceNotFoundException("No se encontró el pabellón con ID: " + id));
    }
    private PabellonResponseDTO toDto(Pabellon p) {
        return new PabellonResponseDTO(p.getId(), p.getNombre(), p.getCapacidad(), p.getTipo());
    }
}
