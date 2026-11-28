package com.repuestos.service;

import org.springframework.lang.NonNull;
import com.repuestos.model.Rol;
import java.util.List;

public interface RolService {
    List<Rol> findAll();
    @NonNull Rol findById(@NonNull Long id);
    Rol save(@NonNull Rol entity);
    void deleteById(@NonNull Long id);
}
