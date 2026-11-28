package com.repuestos.dto.response;

import lombok.Builder;
import lombok.Data;

/** Representación de salida de un tipo de comprobante. */
@Data
@Builder
public class TipoComprobanteResponse {
    private Long idTipoComprobante;
    private String nombre;
}
