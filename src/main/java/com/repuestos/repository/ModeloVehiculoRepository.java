package com.repuestos.repository;

import com.repuestos.model.ModeloVehiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ModeloVehiculoRepository extends JpaRepository<ModeloVehiculo, Long> {
}
