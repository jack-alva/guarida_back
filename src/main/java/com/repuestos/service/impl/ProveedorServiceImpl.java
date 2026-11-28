package com.repuestos.service.impl;

import org.springframework.lang.NonNull;
import com.repuestos.exception.ResourceNotFoundException;
import com.repuestos.model.Proveedor;
import com.repuestos.repository.ProveedorRepository;
import com.repuestos.service.ProveedorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProveedorServiceImpl implements ProveedorService {

    private final ProveedorRepository repository;

    @Override
    public List<Proveedor> findAll() {
        return repository.findAll();
    }

    @Override
    @NonNull
    public Proveedor findById(@NonNull Long id) {
        Proveedor proveedor = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Proveedor", id));
        return java.util.Objects.requireNonNull(proveedor);
    }

    @Override
    public Proveedor save(@NonNull Proveedor entity) {
        return repository.save(entity);
    }

    @Override
    public void deleteById(@NonNull Long id) {
        repository.deleteById(id);
    }
}
