package com.repuestos.service;

import org.springframework.lang.NonNull;
import com.repuestos.model.Proforma;
import java.util.List;

public interface ProformaService {
    List<Proforma> findAll();
    @NonNull Proforma findById(@NonNull Long id);
    Proforma save(@NonNull Proforma entity);
    void deleteById(@NonNull Long id);
}
