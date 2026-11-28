package com.repuestos.service.impl;

import org.springframework.lang.NonNull;
import com.repuestos.exception.ResourceNotFoundException;
import com.repuestos.model.ModeloVehiculo;
import com.repuestos.repository.ModeloVehiculoRepository;
import com.repuestos.service.ModeloVehiculoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ModeloVehiculoServiceImpl implements ModeloVehiculoService {

    private final ModeloVehiculoRepository repository;

    @Override
    public List<ModeloVehiculo> findAll() {
        return repository.findAll();
    }

    @Override
    @NonNull
    public ModeloVehiculo findById(@NonNull Long id) {
        ModeloVehiculo modelo = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ModeloVehiculo", id));
        return java.util.Objects.requireNonNull(modelo);
    }

    @Override
    public ModeloVehiculo save(@NonNull ModeloVehiculo entity) {
        return repository.save(entity);
    }

    @Override
    public void deleteById(@NonNull Long id) {
        repository.deleteById(id);
    }
}
