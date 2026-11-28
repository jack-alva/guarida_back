package com.repuestos.service;

import org.springframework.lang.NonNull;
import com.repuestos.model.MarcaVehiculo;
import java.util.List;

public interface MarcaVehiculoService {
    List<MarcaVehiculo> findAll();
    @NonNull MarcaVehiculo findById(@NonNull Long id);
    MarcaVehiculo save(@NonNull MarcaVehiculo entity);
    void deleteById(@NonNull Long id);
}
