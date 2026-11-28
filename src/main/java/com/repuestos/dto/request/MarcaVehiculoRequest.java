package com.repuestos.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/** Nombre de una marca de vehículos. */
@Data
public class MarcaVehiculoRequest {
    @NotBlank(message = "El nombre de la marca es requerido")
    private String nombre;
}
