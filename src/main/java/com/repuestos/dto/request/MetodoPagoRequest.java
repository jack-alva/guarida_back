package com.repuestos.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/** Nombre de un método de pago presencial. */
@Data
public class MetodoPagoRequest {
    @NotBlank(message = "El nombre del método de pago es requerido")
    private String nombre;
}
