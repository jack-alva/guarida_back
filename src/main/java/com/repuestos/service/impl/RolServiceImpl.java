package com.repuestos.service.impl;

import org.springframework.lang.NonNull;
import com.repuestos.exception.ResourceNotFoundException;
import com.repuestos.model.Rol;
import com.repuestos.repository.RolRepository;
import com.repuestos.service.RolService;
import com.repuestos.exception.BadRequestException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RolServiceImpl implements RolService {

    private final RolRepository repository;

    @Override
    public List<Rol> findAll() {
        return repository.findAll();
    }

    @Override
    @NonNull
    public Rol findById(@NonNull Long id) {
        Rol rol = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Rol", id));
        return java.util.Objects.requireNonNull(rol);
    }

    @Override
    public Rol save(@NonNull Rol entity) {
        // Limita los valores persistidos a los nombres que la seguridad reconoce.
        String nombre = entity.getNombre() == null ? "" : entity.getNombre().trim().toUpperCase();
        try {
            com.repuestos.model.enums.Rol.valueOf(nombre);
        } catch (IllegalArgumentException ex) {
            throw new BadRequestException("El rol debe ser CLIENTE, TRABAJADOR o ADMINISTRADOR.");
        }
        repository.findByNombre(nombre).ifPresent(rolExistente -> {
            if (!rolExistente.getIdRol().equals(entity.getIdRol())) {
                throw new BadRequestException("El nombre del rol ya está registrado.");
            }
        });
        entity.setNombre(nombre);
        return repository.save(entity);
    }

    @Override
    public void deleteById(@NonNull Long id) {
        Rol rol = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Rol", id));

        if (isBaseRole(rol.getNombre())) {
            throw new BadRequestException("Los roles base del sistema no se pueden eliminar.");
        }

        repository.deleteById(id);
    }

    private boolean isBaseRole(String nombre) {
        if (nombre == null) {
            return false;
        }
        try {
            com.repuestos.model.enums.Rol.valueOf(nombre.trim().toUpperCase());
            return true;
        } catch (IllegalArgumentException ignored) {
            return false;
        }
    }
}
