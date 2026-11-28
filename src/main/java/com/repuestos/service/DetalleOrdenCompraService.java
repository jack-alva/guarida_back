package com.repuestos.service;

import org.springframework.lang.NonNull;
import com.repuestos.model.DetalleOrdenCompra;
import java.util.List;

public interface DetalleOrdenCompraService {
    List<DetalleOrdenCompra> findAll();
    @NonNull DetalleOrdenCompra findById(@NonNull Long id);
    DetalleOrdenCompra save(@NonNull DetalleOrdenCompra entity);
    void deleteById(@NonNull Long id);
}
