package com.repuestos.dto.response;

import lombok.Builder;
import lombok.Data;

/** Representación de salida de un estado de proforma. */
@Data
@Builder
public class EstadoProformaResponse {
    private Long idEstadoProforma;
    private String nombre;
}
