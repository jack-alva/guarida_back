package com.repuestos.service;

import org.springframework.lang.NonNull;
import com.repuestos.model.ModeloVehiculo;
import java.util.List;

public interface ModeloVehiculoService {
    List<ModeloVehiculo> findAll();
    @NonNull ModeloVehiculo findById(@NonNull Long id);
    ModeloVehiculo save(@NonNull ModeloVehiculo entity);
    void deleteById(@NonNull Long id);
}
