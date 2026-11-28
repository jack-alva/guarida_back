package com.repuestos.controller;

import org.springframework.lang.NonNull;
import com.repuestos.model.ComprobantePago;
import com.repuestos.service.ComprobantePagoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/api/comprobante-pagos")
@RequiredArgsConstructor
public class ComprobantePagoController {

    private final ComprobantePagoService service;

    @GetMapping
    public ResponseEntity<List<ComprobantePago>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ComprobantePago> getById(@PathVariable @NonNull Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<ComprobantePago> create(@RequestBody ComprobantePago entity) {
        Objects.requireNonNull(entity, "La entidad no puede ser nula.");
        return ResponseEntity.ok(service.save(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ComprobantePago> update(@PathVariable @NonNull Long id, @RequestBody ComprobantePago entity) {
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
