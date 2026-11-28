package com.repuestos.security;

import com.repuestos.model.Usuario;
import com.repuestos.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/** Servicio de Spring Security que busca usuarios por su correo de acceso. */
@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;

    @Override
    public UserDetails loadUserByUsername(String correo) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByCorreo(correo)
                .orElseThrow(() -> new UsernameNotFoundException("No se encontró un usuario con el correo: " + correo));

        String nombreRol = Optional.ofNullable(usuario.getRol())
                .map(rol -> rol.getNombre())
                .orElseThrow(() -> new IllegalStateException("El usuario autenticado no tiene un rol asociado."));

        UserDetails userDetails = User.builder()
                .username(usuario.getCorreo())
                .password(usuario.getPasswordHash())
                .authorities(List.of(new SimpleGrantedAuthority("ROLE_" + nombreRol)))
                .build();
        return userDetails;
    }
}
