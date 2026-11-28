package com.repuestos.dto.response;

import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/** Representación de salida de una orden de compra. */
@Data
@Builder
public class OrdenCompraResponse {
    private Long idOrdenCompra;
    private String codigoOrden;
    private Long proveedorId;
    private String proveedorNombre;
    private Long empleadoId;
    private String codigoEmpleado;
    private Long estadoOrdenId;
    private String estadoOrdenNombre;
    private LocalDateTime fechaEmision;
    private LocalDateTime fechaRecepcion;
    private BigDecimal totalCompra;
}
