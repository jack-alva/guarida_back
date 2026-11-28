package com.repuestos.service;

import org.springframework.lang.NonNull;
import com.repuestos.model.Proveedor;
import java.util.List;

public interface ProveedorService {
    List<Proveedor> findAll();
    @NonNull Proveedor findById(@NonNull Long id);
    Proveedor save(@NonNull Proveedor entity);
    void deleteById(@NonNull Long id);
}
