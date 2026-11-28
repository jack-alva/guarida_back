package com.repuestos.controller;

import org.springframework.lang.NonNull;
import com.repuestos.dto.request.UsuarioRequest;
import com.repuestos.dto.response.UsuarioResponse;
import com.repuestos.model.Usuario;
import com.repuestos.model.Rol;
import com.repuestos.service.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/** Administra cuentas; las respuestas omiten siempre el hash de la contraseña. */
@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService service;

    @GetMapping
    public ResponseEntity<List<UsuarioResponse>> getAll() {
        return ResponseEntity.ok(service.findAll().stream().map(this::toResponse).toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponse> getById(@PathVariable @NonNull Long id) {
        return ResponseEntity.ok(toResponse(service.findById(id)));
    }

    @PostMapping
    public ResponseEntity<UsuarioResponse> create(@Valid @RequestBody UsuarioRequest request) {
        return ResponseEntity.ok(toResponse(service.save(request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsuarioResponse> update(@PathVariable @NonNull Long id, @Valid @RequestBody UsuarioRequest request) {
        return ResponseEntity.ok(toResponse(service.update(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @NonNull Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private UsuarioResponse toResponse(Usuario usuario) {
        Rol rol = Optional.ofNullable(usuario.getRol())
                .orElseThrow(() -> new IllegalStateException("El usuario persistido no tiene un rol asociado."));
        UsuarioResponse response = UsuarioResponse.builder()
                .idUsuario(usuario.getIdUsuario())
                .rolId(rol.getIdRol())
                .rolNombre(rol.getNombre())
                .nombre(usuario.getNombre())
                .apellido(usuario.getApellido())
                .correo(usuario.getCorreo())
                .dni(usuario.getDni())
                .telefono(usuario.getTelefono())
                .fechaRegistro(usuario.getFechaRegistro())
                .build();
        return response;
    }
}
