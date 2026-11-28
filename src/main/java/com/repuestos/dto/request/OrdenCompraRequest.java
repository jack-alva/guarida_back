package com.repuestos.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/** Datos de cabecera de compra; la fecha de emisión la asigna MySQL. */
@Data
public class OrdenCompraRequest {
    @NotBlank(message = "El código de orden es requerido")
    private String codigoOrden;

    @NotNull(message = "El ID del proveedor es requerido")
    private Long proveedorId;

    @NotNull(message = "El ID del empleado es requerido")
    private Long empleadoId;

    @NotNull(message = "El ID del estado de la orden es requerido")
    private Long estadoOrdenId;

    private LocalDateTime fechaRecepcion;
    private BigDecimal totalCompra;
}
