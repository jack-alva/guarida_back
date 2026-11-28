package com.repuestos.service;

import org.springframework.lang.NonNull;
import com.repuestos.model.EstadoOrdenCompra;
import java.util.List;

public interface EstadoOrdenCompraService {
    List<EstadoOrdenCompra> findAll();
    @NonNull EstadoOrdenCompra findById(@NonNull Long id);
    EstadoOrdenCompra save(@NonNull EstadoOrdenCompra entity);
    void deleteById(@NonNull Long id);
}
