package com.repuestos.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.math.BigDecimal;

/** Línea de compra; el subtotal se calcula en el backend a partir de cantidad y costo. */
@Data
public class DetalleOrdenCompraRequest {
    @NotNull(message = "El ID de la orden de compra es requerido")
    private Long ordenCompraId;

    @NotNull(message = "El ID del producto es requerido")
    private Long productoId;

    @NotNull(message = "La cantidad es requerida")
    @Min(value = 1, message = "La cantidad debe ser al menos 1")
    private Integer cantidad;

    @NotNull(message = "El costo unitario es requerido")
    @DecimalMin(value = "0.0", inclusive = false, message = "El costo unitario debe ser mayor a 0")
    private BigDecimal costoUnitario;
}
