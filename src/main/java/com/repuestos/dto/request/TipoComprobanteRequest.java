package com.repuestos.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/** Nombre de un tipo de comprobante de pago. */
@Data
public class TipoComprobanteRequest {
    @NotBlank(message = "El nombre del tipo de comprobante es requerido")
    private String nombre;
}
