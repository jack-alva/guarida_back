package com.repuestos.controller;

import org.springframework.lang.NonNull;
import com.repuestos.model.EstadoOrdenCompra;
import com.repuestos.service.EstadoOrdenCompraService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/api/estado-orden-compras")
@RequiredArgsConstructor
public class EstadoOrdenCompraController {

    private final EstadoOrdenCompraService service;

    @GetMapping
    public ResponseEntity<List<EstadoOrdenCompra>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EstadoOrdenCompra> getById(@PathVariable @NonNull Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<EstadoOrdenCompra> create(@RequestBody EstadoOrdenCompra entity) {
        Objects.requireNonNull(entity, "La entidad no puede ser nula.");
        return ResponseEntity.ok(service.save(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EstadoOrdenCompra> update(@PathVariable @NonNull Long id, @RequestBody EstadoOrdenCompra entity) {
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
