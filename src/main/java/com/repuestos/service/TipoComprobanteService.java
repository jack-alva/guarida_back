package com.repuestos.service;

import org.springframework.lang.NonNull;
import com.repuestos.model.TipoComprobante;
import java.util.List;

public interface TipoComprobanteService {
    List<TipoComprobante> findAll();
    @NonNull TipoComprobante findById(@NonNull Long id);
    TipoComprobante save(@NonNull TipoComprobante entity);
    void deleteById(@NonNull Long id);
}
