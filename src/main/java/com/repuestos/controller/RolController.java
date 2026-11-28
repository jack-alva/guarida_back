package com.repuestos.controller;

import org.springframework.lang.NonNull;
import com.repuestos.dto.request.RolRequest;
import com.repuestos.dto.response.RolResponse;
import com.repuestos.model.Rol;
import com.repuestos.service.RolService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/** Expone la administración de roles persistidos en la tabla rol. */
@RestController
@RequestMapping("/api/roles")
@RequiredArgsConstructor
public class RolController {

    private final RolService service;

    @GetMapping
    public ResponseEntity<List<RolResponse>> getAll() {
        return ResponseEntity.ok(service.findAll().stream().map(this::toResponse).toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RolResponse> getById(@PathVariable @NonNull Long id) {
        return ResponseEntity.ok(toResponse(service.findById(id)));
    }

    @PostMapping
    public ResponseEntity<RolResponse> create(@Valid @RequestBody RolRequest request) {
        Rol rol = new Rol();
        rol.setNombre(request.getNombre().trim().toUpperCase());
        return ResponseEntity.ok(toResponse(service.save(rol)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RolResponse> update(@PathVariable @NonNull Long id, @Valid @RequestBody RolRequest request) {
        Rol rol = service.findById(id);
        rol.setNombre(request.getNombre().trim().toUpperCase());
        return ResponseEntity.ok(toResponse(service.save(rol)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @NonNull Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private RolResponse toResponse(Rol rol) {
        RolResponse response = RolResponse.builder()
                .idRol(rol.getIdRol())
                .nombre(rol.getNombre())
                .build();
        return response;
    }
}
