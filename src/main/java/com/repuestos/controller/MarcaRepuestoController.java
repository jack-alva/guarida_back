package com.repuestos.controller;

import org.springframework.lang.NonNull;
import com.repuestos.model.MarcaRepuesto;
import com.repuestos.service.MarcaRepuestoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/api/marca-repuestos")
@RequiredArgsConstructor
public class MarcaRepuestoController {

    private final MarcaRepuestoService service;

    @GetMapping
    public ResponseEntity<List<MarcaRepuesto>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MarcaRepuesto> getById(@PathVariable @NonNull Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<MarcaRepuesto> create(@RequestBody MarcaRepuesto entity) {
        Objects.requireNonNull(entity, "La entidad no puede ser nula.");
        return ResponseEntity.ok(service.save(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MarcaRepuesto> update(@PathVariable @NonNull Long id, @RequestBody MarcaRepuesto entity) {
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
