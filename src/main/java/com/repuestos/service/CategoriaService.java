package com.repuestos.service;

import org.springframework.lang.NonNull;
import com.repuestos.model.Categoria;
import java.util.List;

public interface CategoriaService {
    List<Categoria> findAll();
    @NonNull Categoria findById(@NonNull Long id);
    Categoria save(@NonNull Categoria entity);
    void deleteById(@NonNull Long id);
}
