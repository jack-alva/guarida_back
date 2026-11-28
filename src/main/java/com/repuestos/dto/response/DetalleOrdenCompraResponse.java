package com.repuestos.dto.response;

import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;

/** Representación de salida de una línea de orden de compra. */
@Data
@Builder
public class DetalleOrdenCompraResponse {
    private Long idDetalleOrden;
    private Long ordenCompraId;
    private String codigoOrden;
    private Long productoId;
    private String productoNombre;
    private Integer cantidad;
    private BigDecimal costoUnitario;
    private BigDecimal subtotal;
}
