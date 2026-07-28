package com.carcel.api.service;

import com.carcel.api.dto.*;
import java.util.List;

public interface InternoService {
    List<InternoResponseDTO> obtenerTodos();
    InternoResponseDTO obtenerPorId(Long id);
    InternoResponseDTO crear(InternoRequestDTO dto);
    InternoResponseDTO actualizar(Long id, InternoRequestDTO dto);
    void eliminar(Long id);
}
