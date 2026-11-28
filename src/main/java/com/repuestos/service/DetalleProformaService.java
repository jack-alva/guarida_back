package com.repuestos.service;

import org.springframework.lang.NonNull;
import com.repuestos.model.DetalleProforma;
import java.util.List;

public interface DetalleProformaService {
    List<DetalleProforma> findAll();
    @NonNull DetalleProforma findById(@NonNull Long id);
    DetalleProforma save(@NonNull DetalleProforma entity);
    void deleteById(@NonNull Long id);
}
