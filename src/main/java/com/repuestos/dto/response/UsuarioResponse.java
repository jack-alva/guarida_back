package com.repuestos.dto.response;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;

/** Datos públicos de usuario; nunca incluye password_hash. */
@Data
@Builder
public class UsuarioResponse {
    private Long idUsuario;
    private Long rolId;
    private String rolNombre;
    private String nombre;
    private String apellido;
    private String correo;
    private String dni;
    private String telefono;
    private LocalDateTime fechaRegistro;
}
