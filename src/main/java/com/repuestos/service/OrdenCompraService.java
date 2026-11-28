package com.repuestos.service;

import org.springframework.lang.NonNull;
import com.repuestos.model.OrdenCompra;
import java.util.List;

public interface OrdenCompraService {
    List<OrdenCompra> findAll();
    @NonNull OrdenCompra findById(@NonNull Long id);
    OrdenCompra save(@NonNull OrdenCompra entity);
    void deleteById(@NonNull Long id);
}
