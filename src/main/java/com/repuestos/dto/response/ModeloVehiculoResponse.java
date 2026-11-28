package com.repuestos.dto.response;

import lombok.Builder;
import lombok.Data;

/** Representación de salida de un modelo y su marca. */
@Data
@Builder
public class ModeloVehiculoResponse {
    private Long idModeloVehiculo;
    private Long marcaVehiculoId;
    private String marcaVehiculoNombre;
    private String nombreModelo;
}
