package com.repuestos.service.impl;

import org.springframework.lang.NonNull;
import com.repuestos.exception.ResourceNotFoundException;
import com.repuestos.model.OrdenCompra;
import com.repuestos.repository.OrdenCompraRepository;
import com.repuestos.service.OrdenCompraService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrdenCompraServiceImpl implements OrdenCompraService {

    private final OrdenCompraRepository repository;

    @Override
    public List<OrdenCompra> findAll() {
        return repository.findAll();
    }

    @Override
    @NonNull
    public OrdenCompra findById(@NonNull Long id) {
        OrdenCompra orden = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("OrdenCompra", id));
        return java.util.Objects.requireNonNull(orden);
    }

    @Override
    public OrdenCompra save(@NonNull OrdenCompra entity) {
        return repository.save(entity);
    }

    @Override
    public void deleteById(@NonNull Long id) {
        repository.deleteById(id);
    }
}
