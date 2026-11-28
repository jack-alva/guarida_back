package com.repuestos.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/** Nombre de un estado disponible para una orden de compra. */
@Data
public class EstadoOrdenCompraRequest {
    @NotBlank(message = "El nombre del estado es requerido")
    private String nombre;
}
