package com.repuestos.controller;

import org.springframework.lang.NonNull;
import com.repuestos.model.ModeloVehiculo;
import com.repuestos.service.ModeloVehiculoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/api/modelo-vehiculos")
@RequiredArgsConstructor
public class ModeloVehiculoController {

    private final ModeloVehiculoService service;

    @GetMapping
    public ResponseEntity<List<ModeloVehiculo>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ModeloVehiculo> getById(@PathVariable @NonNull Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<ModeloVehiculo> create(@RequestBody ModeloVehiculo entity) {
        Objects.requireNonNull(entity, "La entidad no puede ser nula.");
        return ResponseEntity.ok(service.save(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ModeloVehiculo> update(@PathVariable @NonNull Long id, @RequestBody ModeloVehiculo entity) {
        service.findById(id);
        Objects.requireNonNull(entity, "La entidad no puede ser nula.");
        return ResponseEntity.ok(service.save(entity));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @NonNull Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
