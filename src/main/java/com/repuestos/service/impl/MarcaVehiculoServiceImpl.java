package com.repuestos.service.impl;

import org.springframework.lang.NonNull;
import com.repuestos.exception.ResourceNotFoundException;
import com.repuestos.model.MarcaVehiculo;
import com.repuestos.repository.MarcaVehiculoRepository;
import com.repuestos.service.MarcaVehiculoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MarcaVehiculoServiceImpl implements MarcaVehiculoService {

    private final MarcaVehiculoRepository repository;

    @Override
    public List<MarcaVehiculo> findAll() {
        return repository.findAll();
    }

    @Override
    @NonNull
    public MarcaVehiculo findById(@NonNull Long id) {
        MarcaVehiculo marca = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("MarcaVehiculo", id));
        return java.util.Objects.requireNonNull(marca);
    }

    @Override
    public MarcaVehiculo save(@NonNull MarcaVehiculo entity) {
        return repository.save(entity);
    }

    @Override
    public void deleteById(@NonNull Long id) {
        repository.deleteById(id);
    }
}
