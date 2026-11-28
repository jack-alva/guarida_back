package com.repuestos.controller;

import org.springframework.lang.NonNull;
import com.repuestos.model.Proforma;
import com.repuestos.dto.request.ProformaRequest;
import com.repuestos.dto.request.EstadoProformaRequest;
import com.repuestos.service.ProformaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/api/proformas")
@RequiredArgsConstructor
public class ProformaController {

    private final ProformaService service;

    @GetMapping
    public ResponseEntity<List<Proforma>> getAll(Authentication auth) {
        return ResponseEntity.ok(service.findForUser(auth.getName(), esPersonal(auth)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Proforma> getById(@PathVariable @NonNull Long id, Authentication auth) {
        Proforma proforma = service.findById(id);
        verificarAcceso(proforma, auth);
        return ResponseEntity.ok(proforma);
    }

    @GetMapping("/codigo/{codigo}")
    public ResponseEntity<Proforma> getByCodigo(@PathVariable String codigo, Authentication auth) {
        Proforma proforma = service.findByCodigo(codigo);
        verificarAcceso(proforma, auth);
        return ResponseEntity.ok(proforma);
    }

    @PostMapping("/reservar")
    public ResponseEntity<Proforma> reservar(@Valid @RequestBody ProformaRequest request, Authentication auth) {
        return ResponseEntity.ok(service.reservar(auth.getName(), request.getDetalles(), request.getVehiculoCliente(), request.getWhatsapp()));
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<Proforma> actualizarEstado(@PathVariable @NonNull Long id,
            @Valid @RequestBody EstadoProformaRequest request, Authentication auth) {
        Proforma actual = service.findById(id);
        if (!esPersonal(auth)) {
            verificarAcceso(actual, auth);
            if (!"PENDIENTE".equals(actual.getEstadoProforma().getNombre()) || !"CANCELADO".equals(request.getNombre()))
                return ResponseEntity.status(403).build();
        }
        return ResponseEntity.ok(service.actualizarEstado(id, request.getNombre()));
    }

    @PostMapping
    public ResponseEntity<Proforma> create(@RequestBody Proforma entity, Authentication auth) {
        if (!esPersonal(auth)) throw new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.FORBIDDEN);
        Objects.requireNonNull(entity, "La entidad no puede ser nula.");
        return ResponseEntity.ok(service.save(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Proforma> update(@PathVariable @NonNull Long id, @RequestBody Proforma entity, Authentication auth) {
        if (!esPersonal(auth)) throw new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.FORBIDDEN);
        service.findById(id);
        Objects.requireNonNull(entity, "La entidad no puede ser nula.");
        return ResponseEntity.ok(service.save(entity));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @NonNull Long id, Authentication auth) {
        if (!esPersonal(auth)) throw new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.FORBIDDEN);
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private boolean esPersonal(Authentication auth) {
        return auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_TRABAJADOR")
                || a.getAuthority().equals("ROLE_ADMINISTRADOR"));
    }

    private void verificarAcceso(Proforma proforma, Authentication auth) {
        if (!esPersonal(auth) && (proforma.getUsuario() == null || !auth.getName().equals(proforma.getUsuario().getCorreo())))
            throw new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.FORBIDDEN);
    }
}
