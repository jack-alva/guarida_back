package com.repuestos.dto.response;

import lombok.Builder;
import lombok.Data;

/** Representación de salida de un rol. */
@Data
@Builder
public class RolResponse {
    private Long idRol;
    private String nombre;
}
