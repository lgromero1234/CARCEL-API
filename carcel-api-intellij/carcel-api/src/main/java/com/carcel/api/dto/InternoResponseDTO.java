package com.carcel.api.dto;

public record InternoResponseDTO(
    Long id, String nombre, String apellido, String documento,
    String delito, String fechaIngreso, String estado,
    Long pabellonId, String pabellonNombre
) {}
