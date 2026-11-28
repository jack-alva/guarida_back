package com.repuestos.service;

import org.springframework.lang.NonNull;
import com.repuestos.model.Producto;
import java.util.List;

public interface ProductoService {
    List<Producto> findAll();
    @NonNull Producto findById(@NonNull Long id);
    Producto save(@NonNull Producto entity);
    void deleteById(@NonNull Long id);
}
