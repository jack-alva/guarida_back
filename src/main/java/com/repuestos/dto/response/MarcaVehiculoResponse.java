package com.repuestos.dto.response;

import lombok.Builder;
import lombok.Data;

/** Representación de salida de una marca de vehículos. */
@Data
@Builder
public class MarcaVehiculoResponse {
    private Long idMarcaVehiculo;
    private String nombre;
}
