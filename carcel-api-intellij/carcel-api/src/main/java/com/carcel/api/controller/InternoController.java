package com.carcel.api.controller;

import com.carcel.api.dto.*;
import com.carcel.api.service.InternoService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/internos")
public class InternoController {
    private final InternoService service;
    public InternoController(InternoService service) { this.service = service; }

    @GetMapping public ResponseEntity<List<InternoResponseDTO>> todos() { return ResponseEntity.ok(service.obtenerTodos()); }
    @GetMapping("/{id}") public ResponseEntity<InternoResponseDTO> uno(@PathVariable Long id) { return ResponseEntity.ok(service.obtenerPorId(id)); }
    @PostMapping public ResponseEntity<InternoResponseDTO> crear(@Valid @RequestBody InternoRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(dto));
    }
    @PutMapping("/{id}") public ResponseEntity<InternoResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody InternoRequestDTO dto) {
        return ResponseEntity.ok(service.actualizar(id, dto));
    }
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id); return ResponseEntity.noContent().build();
    }
}
