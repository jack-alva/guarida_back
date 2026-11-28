package com.repuestos.service.impl;

import org.springframework.lang.NonNull;
import com.repuestos.exception.ResourceNotFoundException;
import com.repuestos.model.DetalleProforma;
import com.repuestos.repository.DetalleProformaRepository;
import com.repuestos.service.DetalleProformaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DetalleProformaServiceImpl implements DetalleProformaService {

    private final DetalleProformaRepository repository;

    @Override
    public List<DetalleProforma> findAll() {
        return repository.findAll();
    }

    @Override
    @NonNull
    public DetalleProforma findById(@NonNull Long id) {
        DetalleProforma detalle = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("DetalleProforma", id));
        return java.util.Objects.requireNonNull(detalle);
    }

    @Override
    public DetalleProforma save(@NonNull DetalleProforma entity) {
        return repository.save(entity);
    }

    @Override
    public void deleteById(@NonNull Long id) {
        repository.deleteById(id);
    }
}
