package com.repuestos.dto.response;

import lombok.Builder;
import lombok.Data;

/** Representación de salida de una marca de repuestos. */
@Data
@Builder
public class MarcaRepuestoResponse {
    private Long idMarcaRepuesto;
    private String nombre;
}
