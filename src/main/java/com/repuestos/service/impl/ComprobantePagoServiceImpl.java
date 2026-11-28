package com.repuestos.service.impl;

import org.springframework.lang.NonNull;
import com.repuestos.exception.ResourceNotFoundException;
import com.repuestos.model.ComprobantePago;
import com.repuestos.repository.ComprobantePagoRepository;
import com.repuestos.service.ComprobantePagoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ComprobantePagoServiceImpl implements ComprobantePagoService {

    private final ComprobantePagoRepository repository;

    @Override
    public List<ComprobantePago> findAll() {
        return repository.findAll();
    }

    @Override
    @NonNull
    public ComprobantePago findById(@NonNull Long id) {
        ComprobantePago comprobante = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ComprobantePago", id));
        return java.util.Objects.requireNonNull(comprobante);
    }

    @Override
    public ComprobantePago save(@NonNull ComprobantePago entity) {
        return repository.save(entity);
    }

    @Override
    public void deleteById(@NonNull Long id) {
        repository.deleteById(id);
    }
}
