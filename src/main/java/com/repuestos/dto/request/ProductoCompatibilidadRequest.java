package com.repuestos.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

/** Relación entre un producto y un modelo de vehículo compatible. */
@Data
public class ProductoCompatibilidadRequest {
    @NotNull(message = "El ID del producto es requerido")
    private Long productoId;

    @NotNull(message = "El ID del modelo de vehículo es requerido")
    private Long modeloVehiculoId;
}
