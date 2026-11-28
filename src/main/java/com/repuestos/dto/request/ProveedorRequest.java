package com.repuestos.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/** Datos de proveedor alineados con sus columnas y restricciones principales. */
@Data
public class ProveedorRequest {

    @NotBlank(message = "El nombre es requerido")
    private String nombre;

    private String ruc;

    private String telefono;

    private String correo;

    private String direccion;
}
