package com.carcel.api.controller;

import com.carcel.api.dto.*;
import com.carcel.api.service.PabellonService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/pabellones")
public class PabellonController {
    private final PabellonService service;
    public PabellonController(PabellonService service) { this.service = service; }

    @GetMapping public ResponseEntity<List<PabellonResponseDTO>> todos() { return ResponseEntity.ok(service.obtenerTodos()); }
    @GetMapping("/{id}") public ResponseEntity<PabellonResponseDTO> uno(@PathVariable Long id) { return ResponseEntity.ok(service.obtenerPorId(id)); }
    @PostMapping public ResponseEntity<PabellonResponseDTO> crear(@Valid @RequestBody PabellonRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(dto));
    }
    @PutMapping("/{id}") public ResponseEntity<PabellonResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody PabellonRequestDTO dto) {
        return ResponseEntity.ok(service.actualizar(id, dto));
    }
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id); return ResponseEntity.noContent().build();
    }
}
