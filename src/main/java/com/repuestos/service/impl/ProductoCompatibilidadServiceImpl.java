package com.repuestos.service.impl;

import org.springframework.lang.NonNull;
import com.repuestos.exception.ResourceNotFoundException;
import com.repuestos.model.ProductoCompatibilidad;
import com.repuestos.repository.ProductoCompatibilidadRepository;
import com.repuestos.service.ProductoCompatibilidadService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoCompatibilidadServiceImpl implements ProductoCompatibilidadService {

    private final ProductoCompatibilidadRepository repository;

    @Override
    public List<ProductoCompatibilidad> findAll() {
        return repository.findAll();
    }

    @Override
    @NonNull
    public ProductoCompatibilidad findById(@NonNull Long id) {
        ProductoCompatibilidad compatibilidad = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ProductoCompatibilidad", id));
        return java.util.Objects.requireNonNull(compatibilidad);
    }

    @Override
    public ProductoCompatibilidad save(@NonNull ProductoCompatibilidad entity) {
        return repository.save(entity);
    }

    @Override
    public void deleteById(@NonNull Long id) {
        repository.deleteById(id);
    }
}
