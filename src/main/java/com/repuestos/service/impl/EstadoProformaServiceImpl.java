package com.repuestos.service.impl;

import org.springframework.lang.NonNull;
import com.repuestos.exception.ResourceNotFoundException;
import com.repuestos.model.EstadoProforma;
import com.repuestos.repository.EstadoProformaRepository;
import com.repuestos.service.EstadoProformaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EstadoProformaServiceImpl implements EstadoProformaService {

    private final EstadoProformaRepository repository;

    @Override
    public List<EstadoProforma> findAll() {
        return repository.findAll();
    }

    @Override
    @NonNull
    public EstadoProforma findById(@NonNull Long id) {
        EstadoProforma estado = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("EstadoProforma", id));
        return java.util.Objects.requireNonNull(estado);
    }

    @Override
    public EstadoProforma save(@NonNull EstadoProforma entity) {
        return repository.save(entity);
    }

    @Override
    public void deleteById(@NonNull Long id) {
        repository.deleteById(id);
    }
}
