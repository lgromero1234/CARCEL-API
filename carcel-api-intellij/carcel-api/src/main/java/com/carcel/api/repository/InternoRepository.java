package com.carcel.api.repository;

import com.carcel.api.model.Interno;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InternoRepository extends JpaRepository<Interno, Long> {
    boolean existsByDocumento(String documento);
}
