package com.repuestos.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDate;

/** Datos de empleado y referencia al usuario que guarda sus credenciales. */
@Data
public class EmpleadoRequest {
    @NotNull(message = "El ID del usuario es requerido")
    private Long usuarioId;

    @NotBlank(message = "El código de empleado es requerido")
    private String codigoEmpleado;

    private LocalDate fechaIngreso;

    @NotNull(message = "El estado activo es requerido")
    private Boolean activo;
}
