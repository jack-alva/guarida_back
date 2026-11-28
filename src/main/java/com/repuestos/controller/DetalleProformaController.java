package com.repuestos.controller;

import org.springframework.lang.NonNull;
import com.repuestos.model.DetalleProforma;
import com.repuestos.service.DetalleProformaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/api/detalle-proformas")
@RequiredArgsConstructor
public class DetalleProformaController {

    private final DetalleProformaService service;

    @GetMapping
    public ResponseEntity<List<DetalleProforma>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DetalleProforma> getById(@PathVariable @NonNull Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<DetalleProforma> create(@RequestBody DetalleProforma entity) {
        Objects.requireNonNull(entity, "La entidad no puede ser nula.");
        return ResponseEntity.ok(service.save(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DetalleProforma> update(@PathVariable @NonNull Long id, @RequestBody DetalleProforma entity) {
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
