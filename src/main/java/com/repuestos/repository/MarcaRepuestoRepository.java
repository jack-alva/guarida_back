package com.repuestos.repository;

import com.repuestos.model.MarcaRepuesto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MarcaRepuestoRepository extends JpaRepository<MarcaRepuesto, Long> {
}
