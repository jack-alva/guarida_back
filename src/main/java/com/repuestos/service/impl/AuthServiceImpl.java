package com.repuestos.service.impl;

import com.repuestos.dto.request.LoginRequest;
import com.repuestos.dto.request.RegisterRequest;
import com.repuestos.dto.response.AuthResponse;
import com.repuestos.exception.BadRequestException;
import com.repuestos.model.Rol;
import com.repuestos.model.Usuario;
import com.repuestos.repository.RolRepository;
import com.repuestos.repository.UsuarioRepository;
import com.repuestos.security.JwtUtils;
import com.repuestos.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

/** Implementa el registro de clientes y la autenticación mediante correo y contraseña. */
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;

    @Override
    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest request) {
        // Spring Security compara la contraseña recibida con el hash BCrypt guardado.
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                request.getCorreo().trim().toLowerCase(), request.getPassword()));
        Usuario usuario = usuarioRepository.findByCorreo(request.getCorreo().trim().toLowerCase())
                .orElseThrow(() -> new BadRequestException("El correo o la contraseña no son válidos."));
        return crearRespuesta(usuario);
    }

    @Override
    @Transactional
    public AuthResponse register(RegisterRequest request) {
        String correo = request.getCorreo().trim().toLowerCase();
        if (usuarioRepository.existsByCorreo(correo)) {
            throw new BadRequestException("Ya existe una cuenta registrada con ese correo.");
        }

        // El registro público siempre asigna CLIENTE para evitar que alguien se otorgue permisos de trabajador.
        Rol rolCliente = rolRepository.findByNombre(com.repuestos.model.enums.Rol.CLIENTE.name())
                .orElseThrow(() -> new IllegalStateException("No existe el rol CLIENTE en la tabla rol."));
        Usuario usuario = new Usuario();
        usuario.setRol(rolCliente);
        usuario.setNombre(request.getNombre().trim());
        usuario.setApellido(request.getApellido().trim());
        usuario.setCorreo(correo);
        usuario.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        usuario.setDni(request.getDni());
        usuario.setTelefono(request.getTelefono());
        Usuario usuarioGuardado = usuarioRepository.save(usuario);
        return crearRespuesta(usuarioGuardado);
    }

    private AuthResponse crearRespuesta(Usuario usuario) {
        String nombreRol = usuario.getRol().getNombre();
        AuthResponse respuesta = AuthResponse.builder()
                .token(jwtUtils.generateToken(usuario.getCorreo(), Set.of(nombreRol)))
                .tipo("Bearer")
                .idUsuario(usuario.getIdUsuario())
                .nombre(usuario.getNombre())
                .apellido(usuario.getApellido())
                .correo(usuario.getCorreo())
                .roles(Set.of(nombreRol))
                .build();
        return respuesta;
    }
}
