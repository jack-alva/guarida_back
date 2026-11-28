package com.repuestos.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/** Datos de un producto y su cantidad dentro de una solicitud de proforma. */
@Data
public class DetalleProformaRequest {

    private Long proformaId;

    @NotNull(message = "El ID del producto es requerido")
    private Long productoId;

    @NotNull(message = "La cantidad es requerida")
    @Min(value = 1, message = "La cantidad debe ser mínimo 1")
    private Integer cantidad;
}
