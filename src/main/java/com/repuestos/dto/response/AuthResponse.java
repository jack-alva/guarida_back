package com.repuestos.dto.response;

import lombok.Builder;
import lombok.Data;

import java.util.Set;

/** Respuesta de autenticación con el token y los datos públicos del usuario. */
@Data
@Builder
public class AuthResponse {

    private String token;
    private String tipo;
    private Long idUsuario;
    private String nombre;
    private String apellido;
    private String correo;
    private Set<String> roles;
}
