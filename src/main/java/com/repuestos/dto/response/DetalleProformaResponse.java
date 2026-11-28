package com.repuestos.dto.response;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

/** Representación de salida de una línea de detalle de proforma. */
@Data
@Builder
public class DetalleProformaResponse {

    private Long idDetalleProforma;
    private Long proformaId;
    private Long productoId;
    private String productoNombre;
    private Integer cantidad;
    private BigDecimal precioUnitario;
    private BigDecimal subtotal;
}
