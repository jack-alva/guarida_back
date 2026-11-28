package com.repuestos.config;

import com.repuestos.model.Rol;
import com.repuestos.model.Usuario;
import com.repuestos.repository.RolRepository;
import com.repuestos.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationRunner;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

/** Crea los roles base si aún no existen para que el registro de clientes pueda funcionar. */
@Configuration
@RequiredArgsConstructor
public class DatosInicialesConfig {

    private final RolRepository rolRepository;

    @Bean
    public ApplicationRunner crearRolesBase(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder,
            @Value("${app.bootstrap.admin-email:}") String correoAdministrador,
            @Value("${app.bootstrap.admin-password:}") String passwordAdministrador) {
        return args -> {
            for (com.repuestos.model.enums.Rol rolBase : com.repuestos.model.enums.Rol.values()) {
                String nombre = rolBase.name();
                if (rolRepository.findByNombre(nombre).isEmpty()) {
                    Rol rol = new Rol();
                    rol.setNombre(nombre);
                    rolRepository.save(rol);
                }
            }
            // La cuenta inicial solo se crea cuando el equipo configura ambos valores secretos.
            if (correoAdministrador.isBlank() != passwordAdministrador.isBlank()) {
                throw new IllegalStateException("Configura juntos BOOTSTRAP_ADMIN_EMAIL y BOOTSTRAP_ADMIN_PASSWORD, o deja ambos vacíos.");
            }
            if (!correoAdministrador.isBlank()) {
                String correo = correoAdministrador.trim().toLowerCase();
                if (!usuarioRepository.existsByCorreo(correo)) {
                    Rol rolAdmin = rolRepository.findByNombre(com.repuestos.model.enums.Rol.ADMINISTRADOR.name())
                            .orElseThrow();
                    Usuario usuarioAdmin = new Usuario();
                    usuarioAdmin.setRol(rolAdmin);
                    usuarioAdmin.setNombre("Administrador");
                    usuarioAdmin.setApellido("Sistema");
                    usuarioAdmin.setCorreo(correo);
                    usuarioAdmin.setPasswordHash(passwordEncoder.encode(passwordAdministrador));
                    usuarioRepository.save(usuarioAdmin);
                }
            }
        };
    }
}
