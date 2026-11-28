package com.repuestos.service;

import org.springframework.lang.NonNull;
import com.repuestos.model.MarcaRepuesto;
import java.util.List;

public interface MarcaRepuestoService {
    List<MarcaRepuesto> findAll();
    @NonNull MarcaRepuesto findById(@NonNull Long id);
    MarcaRepuesto save(@NonNull MarcaRepuesto entity);
    void deleteById(@NonNull Long id);
}
