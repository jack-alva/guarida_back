package com.repuestos.service.impl;

import org.springframework.lang.NonNull;
import com.repuestos.exception.ResourceNotFoundException;
import com.repuestos.model.MetodoPago;
import com.repuestos.repository.MetodoPagoRepository;
import com.repuestos.service.MetodoPagoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MetodoPagoServiceImpl implements MetodoPagoService {

    private final MetodoPagoRepository repository;

    @Override
    public List<MetodoPago> findAll() {
        return repository.findAll();
    }

    @Override
    @NonNull
    public MetodoPago findById(@NonNull Long id) {
        MetodoPago metodoPago = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("MetodoPago", id));
        return java.util.Objects.requireNonNull(metodoPago);
    }

    @Override
    public MetodoPago save(@NonNull MetodoPago entity) {
        return repository.save(entity);
    }

    @Override
    public void deleteById(@NonNull Long id) {
        repository.deleteById(id);
    }
}
