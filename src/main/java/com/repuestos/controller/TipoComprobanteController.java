package com.repuestos.controller;

import org.springframework.lang.NonNull;
import com.repuestos.model.TipoComprobante;
import com.repuestos.service.TipoComprobanteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/api/tipo-comprobantes")
@RequiredArgsConstructor
public class TipoComprobanteController {

    private final TipoComprobanteService service;

    @GetMapping
    public ResponseEntity<List<TipoComprobante>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TipoComprobante> getById(@PathVariable @NonNull Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<TipoComprobante> create(@RequestBody TipoComprobante entity) {
        Objects.requireNonNull(entity, "La entidad no puede ser nula.");
        return ResponseEntity.ok(service.save(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TipoComprobante> update(@PathVariable @NonNull Long id, @RequestBody TipoComprobante entity) {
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
