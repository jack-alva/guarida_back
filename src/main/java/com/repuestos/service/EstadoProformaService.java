package com.repuestos.service;

import org.springframework.lang.NonNull;
import com.repuestos.model.EstadoProforma;
import java.util.List;

public interface EstadoProformaService {
    List<EstadoProforma> findAll();
    @NonNull EstadoProforma findById(@NonNull Long id);
    EstadoProforma save(@NonNull EstadoProforma entity);
    void deleteById(@NonNull Long id);
}
