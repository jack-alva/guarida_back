package com.repuestos.service.impl;

import org.springframework.lang.NonNull;
import com.repuestos.model.Empleado;
import com.repuestos.model.Usuario;
import com.repuestos.dto.request.EmpleadoRequest;
import com.repuestos.exception.BadRequestException;
import com.repuestos.exception.ResourceNotFoundException;
import com.repuestos.repository.EmpleadoRepository;
import com.repuestos.repository.UsuarioRepository;
import com.repuestos.service.EmpleadoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmpleadoServiceImpl implements EmpleadoService {

    private final EmpleadoRepository repository;
    private final UsuarioRepository usuarioRepository;

    @Override
    public List<Empleado> findAll() {
        return repository.findAll();
    }

    @Override
    @NonNull
    public Empleado findById(@NonNull Long id) {
        Empleado empleado = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Empleado", id));
        return java.util.Objects.requireNonNull(empleado);
    }

    @Override
    @Transactional
    public Empleado save(EmpleadoRequest request) {
        Long usuarioId = request.getUsuarioId();
        if (usuarioId == null) {
            throw new BadRequestException("El usuario es obligatorio.");
        }
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario", usuarioId));
        if (usuario.getRol() == null || !com.repuestos.model.enums.Rol.TRABAJADOR.name().equals(usuario.getRol().getNombre())) {
            throw new BadRequestException("El usuario debe tener el rol TRABAJADOR para registrarse como empleado.");
        }
        if (repository.existsByUsuario_IdUsuario(usuarioId)) {
            throw new BadRequestException("El usuario ya tiene un registro de empleado.");
        }
        validarCodigo(request.getCodigoEmpleado());
        Empleado empleado = new Empleado();
        empleado.setUsuario(usuario);
        empleado.setCodigoEmpleado(request.getCodigoEmpleado().trim());
        empleado.setFechaIngreso(request.getFechaIngreso());
        empleado.setActivo(request.getActivo());
        Empleado empleadoGuardado = repository.save(empleado);
        return empleadoGuardado;
    }

    @Override
    @Transactional
    public Empleado update(@NonNull Long id, EmpleadoRequest request) {
        Empleado empleado = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Empleado", id));
        Long usuarioId = request.getUsuarioId();
        if (usuarioId == null) {
            throw new BadRequestException("El usuario es obligatorio.");
        }
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario", usuarioId));
        if (usuario.getRol() == null || !com.repuestos.model.enums.Rol.TRABAJADOR.name().equals(usuario.getRol().getNombre())) {
            throw new BadRequestException("El usuario debe tener el rol TRABAJADOR para registrarse como empleado.");
        }
        repository.findByUsuario_IdUsuario(usuarioId).ifPresent(otro -> {
            if (!otro.getIdEmpleado().equals(id)) {
                throw new BadRequestException("El usuario ya está asociado a otro empleado.");
            }
        });
        validarCodigo(request.getCodigoEmpleado(), id);
        empleado.setUsuario(usuario);
        empleado.setCodigoEmpleado(request.getCodigoEmpleado().trim());
        empleado.setFechaIngreso(request.getFechaIngreso());
        empleado.setActivo(request.getActivo());
        return repository.save(empleado);
    }

    private void validarCodigo(String codigo) { validarCodigo(codigo, null); }

    private void validarCodigo(String codigo, Long idActual) {
        if (repository.existsByCodigoEmpleado(codigo.trim())) {
            boolean esElMismo = idActual != null && repository.findById(idActual)
                    .map(empleado -> empleado.getCodigoEmpleado().equalsIgnoreCase(codigo.trim())).orElse(false);
            if (!esElMismo) throw new BadRequestException("El código de empleado ya está registrado.");
        }
    }

    @Override
    public void deleteById(@NonNull Long id) {
        repository.deleteById(id);
    }
}
