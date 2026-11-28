package com.repuestos.service.impl;

import org.springframework.lang.NonNull;
import com.repuestos.exception.ResourceNotFoundException;
import com.repuestos.model.TipoComprobante;
import com.repuestos.repository.TipoComprobanteRepository;
import com.repuestos.service.TipoComprobanteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TipoComprobanteServiceImpl implements TipoComprobanteService {

    private final TipoComprobanteRepository repository;

    @Override
    public List<TipoComprobante> findAll() {
        return repository.findAll();
    }

    @Override
    @NonNull
    public TipoComprobante findById(@NonNull Long id) {
        TipoComprobante tipo = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("TipoComprobante", id));
        return java.util.Objects.requireNonNull(tipo);
    }

    @Override
    public TipoComprobante save(@NonNull TipoComprobante entity) {
        return repository.save(entity);
    }

    @Override
    public void deleteById(@NonNull Long id) {
        repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("TipoComprobante", id));
        repository.deleteById(id);
    }
}
