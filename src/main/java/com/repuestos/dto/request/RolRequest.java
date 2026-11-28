package com.repuestos.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/** Nombre de un rol admitido por la aplicación. */
@Data
public class RolRequest {
    @NotBlank(message = "El nombre del rol es requerido")
    private String nombre;
}
