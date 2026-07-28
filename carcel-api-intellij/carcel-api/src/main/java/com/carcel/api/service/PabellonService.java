package com.carcel.api.service;

import com.carcel.api.dto.*;
import java.util.List;

public interface PabellonService {
    List<PabellonResponseDTO> obtenerTodos();
    PabellonResponseDTO obtenerPorId(Long id);
    PabellonResponseDTO crear(PabellonRequestDTO dto);
    PabellonResponseDTO actualizar(Long id, PabellonRequestDTO dto);
    void eliminar(Long id);
}
