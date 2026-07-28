package com.carcel.api.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pabellones")
public class Pabellon {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private String nombre;
    @Column(nullable = false)
    private Integer capacidad;
    @Column(nullable = false)
    private String tipo;

    @OneToMany(mappedBy = "pabellon")
    private List<Interno> internos = new ArrayList<>();

    public Pabellon() {}
    public Pabellon(String nombre, Integer capacidad, String tipo) {
        this.nombre = nombre; this.capacidad = capacidad; this.tipo = tipo;
    }
    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Integer getCapacidad() { return capacidad; }
    public void setCapacidad(Integer capacidad) { this.capacidad = capacidad; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public List<Interno> getInternos() { return internos; }
    public void setInternos(List<Interno> internos) { this.internos = internos; }
}
