package com.repuestos.service.impl;

import org.springframework.lang.NonNull;
import com.repuestos.exception.ResourceNotFoundException;
import com.repuestos.model.MarcaRepuesto;
import com.repuestos.repository.MarcaRepuestoRepository;
import com.repuestos.service.MarcaRepuestoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MarcaRepuestoServiceImpl implements MarcaRepuestoService {

    private final MarcaRepuestoRepository repository;

    @Override
    public List<MarcaRepuesto> findAll() {
        return repository.findAll();
    }

    @Override
    @NonNull
    public MarcaRepuesto findById(@NonNull Long id) {
        MarcaRepuesto marca = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("MarcaRepuesto", id));
        return java.util.Objects.requireNonNull(marca);
    }

    @Override
    public MarcaRepuesto save(@NonNull MarcaRepuesto entity) {
        return repository.save(entity);
    }

    @Override
    public void deleteById(@NonNull Long id) {
        repository.deleteById(id);
    }
}
