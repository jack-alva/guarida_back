package com.repuestos.service;

import org.springframework.lang.NonNull;
import com.repuestos.model.ComprobantePago;
import java.util.List;

public interface ComprobantePagoService {
    List<ComprobantePago> findAll();
    @NonNull ComprobantePago findById(@NonNull Long id);
    ComprobantePago save(@NonNull ComprobantePago entity);
    void deleteById(@NonNull Long id);
}
