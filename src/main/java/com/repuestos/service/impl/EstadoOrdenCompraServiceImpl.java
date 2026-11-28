package com.repuestos.service.impl;

import org.springframework.lang.NonNull;
import com.repuestos.exception.ResourceNotFoundException;
import com.repuestos.model.EstadoOrdenCompra;
import com.repuestos.repository.EstadoOrdenCompraRepository;
import com.repuestos.service.EstadoOrdenCompraService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EstadoOrdenCompraServiceImpl implements EstadoOrdenCompraService {

    private final EstadoOrdenCompraRepository repository;

    @Override
    public List<EstadoOrdenCompra> findAll() {
        return repository.findAll();
    }

    @Override
    @NonNull
    public EstadoOrdenCompra findById(@NonNull Long id) {
        EstadoOrdenCompra estado = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("EstadoOrdenCompra", id));
        return java.util.Objects.requireNonNull(estado);
    }

    @Override
    public EstadoOrdenCompra save(@NonNull EstadoOrdenCompra entity) {
        return repository.save(entity);
    }

    @Override
    public void deleteById(@NonNull Long id) {
        repository.deleteById(id);
    }
}
