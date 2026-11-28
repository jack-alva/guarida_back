package com.repuestos.dto.response;

import lombok.Builder;
import lombok.Data;

/** Representación de salida de un estado de orden de compra. */
@Data
@Builder
public class EstadoOrdenCompraResponse {
    private Long idEstadoOrden;
    private String nombre;
}
