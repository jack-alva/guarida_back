package com.repuestos.service;

import org.springframework.lang.NonNull;
import com.repuestos.model.MetodoPago;
import java.util.List;

public interface MetodoPagoService {
    List<MetodoPago> findAll();
    @NonNull MetodoPago findById(@NonNull Long id);
    MetodoPago save(@NonNull MetodoPago entity);
    void deleteById(@NonNull Long id);
}
