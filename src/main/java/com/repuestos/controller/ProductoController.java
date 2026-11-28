package com.repuestos.controller;

import org.springframework.lang.NonNull;
import com.repuestos.model.Producto;
import com.repuestos.service.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor
public class ProductoController {

    private final ProductoService service;

    @GetMapping
    public ResponseEntity<List<Producto>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Producto> getById(@PathVariable @NonNull Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<Producto> create(@RequestBody Producto entity) {
        Objects.requireNonNull(entity, "La entidad no puede ser nula.");
        return ResponseEntity.ok(service.save(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Producto> update(@PathVariable @NonNull Long id, @RequestBody Producto entity) {
        Producto existente = service.findById(id);
        Objects.requireNonNull(entity, "La entidad no puede ser nula.");
        // El formulario del panel no edita la ficha técnica: si no llega, se conserva la guardada.
        if (entity.getEspecificaciones() == null) entity.setEspecificaciones(existente.getEspecificaciones());
        return ResponseEntity.ok(service.save(entity));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @NonNull Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
