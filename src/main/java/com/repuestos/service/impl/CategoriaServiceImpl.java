package com.repuestos.service.impl;

import org.springframework.lang.NonNull;
import com.repuestos.exception.ResourceNotFoundException;
import com.repuestos.model.Categoria;
import com.repuestos.repository.CategoriaRepository;
import com.repuestos.service.CategoriaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoriaServiceImpl implements CategoriaService {

    private final CategoriaRepository repository;

    @Override
    public List<Categoria> findAll() {
        return repository.findAll();
    }

    @Override
    @NonNull
    public Categoria findById(@NonNull Long id) {
        Categoria categoria = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria", id));
        return java.util.Objects.requireNonNull(categoria);
    }

    @Override
    public Categoria save(@NonNull Categoria entity) {
        return repository.save(entity);
    }

    @Override
    public void deleteById(@NonNull Long id) {
        repository.deleteById(id);
    }
}
