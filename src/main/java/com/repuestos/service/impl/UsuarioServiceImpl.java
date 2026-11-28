package com.repuestos.service.impl;

import org.springframework.lang.NonNull;
import com.repuestos.model.Usuario;
import com.repuestos.model.Rol;
import com.repuestos.dto.request.UsuarioRequest;
import com.repuestos.repository.UsuarioRepository;
import com.repuestos.repository.RolRepository;
import com.repuestos.service.UsuarioService;
import com.repuestos.exception.BadRequestException;
import com.repuestos.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository repository;
    private final RolRepository rolRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public List<Usuario> findAll() {
        return repository.findAll();
    }

    @Override
    @NonNull
    public Usuario findById(@NonNull Long id) {
        Usuario usuario = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario", id));
        return java.util.Objects.requireNonNull(usuario);
    }

    @Override
    @Transactional
    public Usuario save(UsuarioRequest request) {
        String correo = request.getCorreo() == null ? "" : request.getCorreo().trim().toLowerCase();
        String password = request.getPassword() == null ? "" : request.getPassword();

        if (correo.isBlank()) {
            throw new BadRequestException("El correo es obligatorio.");
        }
        if (password.isBlank()) {
            throw new BadRequestException("La contraseña es obligatoria.");
        }
        if (repository.existsByCorreo(correo)) {
            throw new BadRequestException("Ya existe una cuenta registrada con ese correo.");
        }
        Long rolId = request.getRolId();
        if (rolId == null) {
            throw new BadRequestException("El rol es obligatorio.");
        }
        Rol rol = rolRepository.findById(rolId)
                .orElseThrow(() -> new ResourceNotFoundException("Rol", rolId));
        Usuario usuario = new Usuario();
        usuario.setRol(rol);
        usuario.setNombre(request.getNombre().trim());
        usuario.setApellido(request.getApellido().trim());
        usuario.setCorreo(correo);
        usuario.setPasswordHash(passwordEncoder.encode(password));
        usuario.setDni(request.getDni());
        usuario.setTelefono(request.getTelefono());
        Usuario usuarioGuardado = repository.save(usuario);
        return usuarioGuardado;
    }

    @Override
    @Transactional
    public Usuario update(@NonNull Long id, UsuarioRequest request) {
        Usuario usuario = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario", id));
        String correo = request.getCorreo() == null ? "" : request.getCorreo().trim().toLowerCase();
        String password = request.getPassword() == null ? "" : request.getPassword();

        if (correo.isBlank()) {
            throw new BadRequestException("El correo es obligatorio.");
        }
        if (password.isBlank()) {
            throw new BadRequestException("La contraseña es obligatoria.");
        }
        if (!usuario.getCorreo().equalsIgnoreCase(correo) && repository.existsByCorreo(correo)) {
            throw new BadRequestException("Ya existe una cuenta registrada con ese correo.");
        }
        Long rolId = request.getRolId();
        if (rolId == null) {
            throw new BadRequestException("El rol es obligatorio.");
        }
        Rol rol = rolRepository.findById(rolId)
                .orElseThrow(() -> new ResourceNotFoundException("Rol", rolId));
        usuario.setRol(rol);
        usuario.setNombre(request.getNombre().trim());
        usuario.setApellido(request.getApellido().trim());
        usuario.setCorreo(correo);
        usuario.setPasswordHash(passwordEncoder.encode(password));
        usuario.setDni(request.getDni());
        usuario.setTelefono(request.getTelefono());
        return repository.save(usuario);
    }

    @Override
    public void deleteById(@NonNull Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Usuario", id);
        }
        repository.deleteById(id);
    }
}
