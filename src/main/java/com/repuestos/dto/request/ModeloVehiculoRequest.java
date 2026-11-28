package com.repuestos.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/** Modelo de vehículo asociado a una marca mediante su ID. */
@Data
public class ModeloVehiculoRequest {
    @NotNull(message = "El ID de la marca del vehículo es requerido")
    private Long marcaVehiculoId;

    @NotBlank(message = "El nombre del modelo es requerido")
    private String nombreModelo;
}
