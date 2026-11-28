package com.repuestos.dto.response;

import lombok.Builder;
import lombok.Data;

/** Representación de salida de un proveedor. */
@Data
@Builder
public class ProveedorResponse {

    private Long idProveedor;
    private String nombre;
    private String ruc;
    private String telefono;
    private String correo;
    private String direccion;
}
