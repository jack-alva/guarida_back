package com.repuestos.dto.response;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDate;

/** Representación de salida de un empleado y su usuario asociado. */
@Data
@Builder
public class EmpleadoResponse {
    private Long idEmpleado;
    private Long usuarioId;
    private String codigoEmpleado;
    private LocalDate fechaIngreso;
    private Boolean activo;
}
