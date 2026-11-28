package com.repuestos.dto.response;

import lombok.Builder;
import lombok.Data;

/** Representación de salida de un método de pago. */
@Data
@Builder
public class MetodoPagoResponse {
    private Long idMetodoPago;
    private String nombre;
}
