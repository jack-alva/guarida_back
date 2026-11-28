package com.repuestos.controller;

import org.springframework.lang.NonNull;
import com.repuestos.model.EstadoProforma;
import com.repuestos.service.EstadoProformaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/api/estado-proformas")
@RequiredArgsConstructor
public class EstadoProformaController {

    private final EstadoProformaService service;

    @GetMapping
    public ResponseEntity<List<EstadoProforma>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EstadoProforma> getById(@PathVariable @NonNull Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<EstadoProforma> create(@RequestBody EstadoProforma entity) {
        Objects.requireNonNull(entity, "La entidad no puede ser nula.");
        return ResponseEntity.ok(service.save(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EstadoProforma> update(@PathVariable @NonNull Long id, @RequestBody EstadoProforma entity) {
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
