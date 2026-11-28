package com.repuestos.service.impl;

import org.springframework.lang.NonNull;
import com.repuestos.exception.ResourceNotFoundException;
import com.repuestos.model.Proforma;
import com.repuestos.repository.ProformaRepository;
import com.repuestos.service.ProformaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProformaServiceImpl implements ProformaService {

    private final ProformaRepository repository;

    @Override
    public List<Proforma> findAll() {
        return repository.findAll();
    }

    @Override
    @NonNull
    public Proforma findById(@NonNull Long id) {
        Proforma proforma = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Proforma", id));
        return java.util.Objects.requireNonNull(proforma);
    }

    @Override
    public Proforma save(@NonNull Proforma entity) {
        return repository.save(entity);
    }

    @Override
    public void deleteById(@NonNull Long id) {
        repository.deleteById(id);
    }
}
