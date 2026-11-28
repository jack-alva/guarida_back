package com.repuestos.repository;

import com.repuestos.model.EstadoProforma;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EstadoProformaRepository extends JpaRepository<EstadoProforma, Long> {
    java.util.Optional<EstadoProforma> findByNombre(String nombre);
}
