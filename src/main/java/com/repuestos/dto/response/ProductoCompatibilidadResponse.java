package com.repuestos.dto.response;

import lombok.Builder;
import lombok.Data;

/** Representación de salida de la compatibilidad entre producto y vehículo. */
@Data
@Builder
public class ProductoCompatibilidadResponse {
    private Long idCompatibilidad;
    private Long productoId;
    private String productoNombre;
    private Long modeloVehiculoId;
    private String modeloVehiculoNombre;
    private String marcaVehiculoNombre;
}
