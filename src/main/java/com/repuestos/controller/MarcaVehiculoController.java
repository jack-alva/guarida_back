package com.repuestos.controller;

import org.springframework.lang.NonNull;
import com.repuestos.model.MarcaVehiculo;
import com.repuestos.service.MarcaVehiculoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/api/marca-vehiculos")
@RequiredArgsConstructor
public class MarcaVehiculoController {

    private final MarcaVehiculoService service;

    @GetMapping
    public ResponseEntity<List<MarcaVehiculo>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MarcaVehiculo> getById(@PathVariable @NonNull Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<MarcaVehiculo> create(@RequestBody MarcaVehiculo entity) {
        Objects.requireNonNull(entity, "La entidad no puede ser nula.");
        return ResponseEntity.ok(service.save(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MarcaVehiculo> update(@PathVariable @NonNull Long id, @RequestBody MarcaVehiculo entity) {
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
