package com.carcel.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class InternoRequestDTO {
    @NotBlank(message = "El nombre es obligatorio") private String nombre;
    @NotBlank(message = "El apellido es obligatorio") private String apellido;
    @NotBlank(message = "El documento es obligatorio") private String documento;
    @NotBlank(message = "El delito es obligatorio") private String delito;
    @NotBlank(message = "La fecha de ingreso es obligatoria") private String fechaIngreso;
    @NotBlank(message = "El estado es obligatorio") private String estado;
    @NotNull(message = "El pabellón es obligatorio") private Long pabellonId;

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public String getDocumento() { return documento; }
    public void setDocumento(String documento) { this.documento = documento; }
    public String getDelito() { return delito; }
    public void setDelito(String delito) { this.delito = delito; }
    public String getFechaIngreso() { return fechaIngreso; }
    public void setFechaIngreso(String fechaIngreso) { this.fechaIngreso = fechaIngreso; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public Long getPabellonId() { return pabellonId; }
    public void setPabellonId(Long pabellonId) { this.pabellonId = pabellonId; }
}
