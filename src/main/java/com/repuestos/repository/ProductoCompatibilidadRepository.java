package com.repuestos.repository;

import com.repuestos.model.ProductoCompatibilidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoCompatibilidadRepository extends JpaRepository<ProductoCompatibilidad, Long> {
}
