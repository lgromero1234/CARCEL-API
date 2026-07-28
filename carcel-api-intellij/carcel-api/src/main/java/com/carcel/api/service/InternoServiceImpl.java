package com.carcel.api.service;

import com.carcel.api.dto.*;
import com.carcel.api.exception.ResourceNotFoundException;
import com.carcel.api.model.*;
import com.carcel.api.repository.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class InternoServiceImpl implements InternoService {
    private final InternoRepository internoRepository;
    private final PabellonRepository pabellonRepository;

    public InternoServiceImpl(InternoRepository internoRepository, PabellonRepository pabellonRepository) {
        this.internoRepository = internoRepository; this.pabellonRepository = pabellonRepository;
    }

    public List<InternoResponseDTO> obtenerTodos() {
        return internoRepository.findAll().stream().map(this::toDto).toList();
    }
    public InternoResponseDTO obtenerPorId(Long id) { return toDto(find(id)); }

    public InternoResponseDTO crear(InternoRequestDTO dto) {
        Interno i = new Interno();
        map(i, dto);
        return toDto(internoRepository.save(i));
    }

    public InternoResponseDTO actualizar(Long id, InternoRequestDTO dto) {
        Interno i = find(id);
        map(i, dto);
        return toDto(internoRepository.save(i));
    }

    public void eliminar(Long id) { internoRepository.delete(find(id)); }

    private void map(Interno i, InternoRequestDTO dto) {
        Pabellon p = pabellonRepository.findById(dto.getPabellonId()).orElseThrow(() ->
            new ResourceNotFoundException("No se encontró el pabellón con ID: " + dto.getPabellonId()));
        i.setNombre(dto.getNombre()); i.setApellido(dto.getApellido());
        i.setDocumento(dto.getDocumento()); i.setDelito(dto.getDelito());
        i.setFechaIngreso(dto.getFechaIngreso()); i.setEstado(dto.getEstado()); i.setPabellon(p);
    }
    private Interno find(Long id) {
        return internoRepository.findById(id).orElseThrow(() ->
            new ResourceNotFoundException("No se encontró el interno con ID: " + id));
    }
    private InternoResponseDTO toDto(Interno i) {
        return new InternoResponseDTO(i.getId(), i.getNombre(), i.getApellido(), i.getDocumento(),
            i.getDelito(), i.getFechaIngreso(), i.getEstado(), i.getPabellon().getId(), i.getPabellon().getNombre());
    }
}
