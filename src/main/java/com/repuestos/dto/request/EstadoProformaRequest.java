package com.repuestos.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/** Nombre de un estado disponible para una proforma. */
@Data
public class EstadoProformaRequest {
    @NotBlank(message = "El nombre del estado es requerido")
    private String nombre;
}
