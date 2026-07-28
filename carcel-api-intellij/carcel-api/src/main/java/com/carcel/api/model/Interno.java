package com.carcel.api.model;

import jakarta.persistence.*;

@Entity
@Table(name = "internos")
public class Interno {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false) private String nombre;
    @Column(nullable = false) private String apellido;
    @Column(nullable = false, unique = true) private String documento;
    @Column(nullable = false) private String delito;
    @Column(nullable = false) private String fechaIngreso;
    @Column(nullable = false) private String estado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pabellon_id", nullable = false)
    private Pabellon pabellon;

    public Interno() {}
    public Long getId() { return id; }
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
    public Pabellon getPabellon() { return pabellon; }
    public void setPabellon(Pabellon pabellon) { this.pabellon = pabellon; }
}
