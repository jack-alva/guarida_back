package com.repuestos.controller;

import org.springframework.lang.NonNull;
import com.repuestos.dto.request.EmpleadoRequest;
import com.repuestos.dto.response.EmpleadoResponse;
import com.repuestos.model.Empleado;
import com.repuestos.service.EmpleadoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/** Administra la ficha laboral separada de la cuenta y credenciales del usuario. */
@RestController
@RequestMapping("/api/empleados")
@RequiredArgsConstructor
public class EmpleadoController {

    private final EmpleadoService service;

    @GetMapping
    public ResponseEntity<List<EmpleadoResponse>> getAll() {
        return ResponseEntity.ok(service.findAll().stream().map(this::toResponse).toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmpleadoResponse> getById(@PathVariable @NonNull Long id) {
        return ResponseEntity.ok(toResponse(service.findById(id)));
    }

    @PostMapping
    public ResponseEntity<EmpleadoResponse> create(@Valid @RequestBody EmpleadoRequest request) {
        return ResponseEntity.ok(toResponse(service.save(request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmpleadoResponse> update(@PathVariable @NonNull Long id, @Valid @RequestBody EmpleadoRequest request) {
        return ResponseEntity.ok(toResponse(service.update(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @NonNull Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private EmpleadoResponse toResponse(Empleado empleado) {
        EmpleadoResponse response = EmpleadoResponse.builder()
                .idEmpleado(empleado.getIdEmpleado())
                .usuarioId(java.util.Optional.ofNullable(empleado.getUsuario())
                        .map(usuario -> usuario.getIdUsuario())
                        .orElseThrow(() -> new IllegalStateException("El empleado persistido no tiene un usuario asociado.")))
                .codigoEmpleado(empleado.getCodigoEmpleado())
                .fechaIngreso(empleado.getFechaIngreso())
                .activo(empleado.getActivo())
                .build();
        return response;
    }
}
