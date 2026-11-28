package com.repuestos.service;

import org.springframework.lang.NonNull;
import com.repuestos.model.ProductoCompatibilidad;
import java.util.List;

public interface ProductoCompatibilidadService {
    List<ProductoCompatibilidad> findAll();
    @NonNull ProductoCompatibilidad findById(@NonNull Long id);
    ProductoCompatibilidad save(@NonNull ProductoCompatibilidad entity);
    void deleteById(@NonNull Long id);
}
