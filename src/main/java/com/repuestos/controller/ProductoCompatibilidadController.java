package com.repuestos.controller;

import org.springframework.lang.NonNull;
import com.repuestos.model.ProductoCompatibilidad;
import com.repuestos.service.ProductoCompatibilidadService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/api/producto-compatibilidades")
@RequiredArgsConstructor
public class ProductoCompatibilidadController {

    private final ProductoCompatibilidadService service;

    @GetMapping
    public ResponseEntity<List<ProductoCompatibilidad>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoCompatibilidad> getById(@PathVariable @NonNull Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<ProductoCompatibilidad> create(@RequestBody ProductoCompatibilidad entity) {
        Objects.requireNonNull(entity, "La entidad no puede ser nula.");
        return ResponseEntity.ok(service.save(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoCompatibilidad> update(@PathVariable @NonNull Long id, @RequestBody ProductoCompatibilidad entity) {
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
