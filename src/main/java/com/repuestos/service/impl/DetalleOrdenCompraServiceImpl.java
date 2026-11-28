package com.repuestos.service.impl;

import org.springframework.lang.NonNull;
import com.repuestos.exception.ResourceNotFoundException;
import com.repuestos.model.DetalleOrdenCompra;
import com.repuestos.repository.DetalleOrdenCompraRepository;
import com.repuestos.service.DetalleOrdenCompraService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DetalleOrdenCompraServiceImpl implements DetalleOrdenCompraService {

    private final DetalleOrdenCompraRepository repository;

    @Override
    public List<DetalleOrdenCompra> findAll() {
        return repository.findAll();
    }

    @Override
    @NonNull
    public DetalleOrdenCompra findById(@NonNull Long id) {
        DetalleOrdenCompra detalle = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("DetalleOrdenCompra", id));
        return java.util.Objects.requireNonNull(detalle);
    }

    @Override
    public DetalleOrdenCompra save(@NonNull DetalleOrdenCompra entity) {
        return repository.save(entity);
    }

    @Override
    public void deleteById(@NonNull Long id) {
        repository.deleteById(id);
    }
}
