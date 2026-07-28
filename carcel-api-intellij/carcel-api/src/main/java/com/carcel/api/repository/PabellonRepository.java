package com.carcel.api.repository;

import com.carcel.api.model.Pabellon;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PabellonRepository extends JpaRepository<Pabellon, Long> {
    boolean existsByNombre(String nombre);
}
