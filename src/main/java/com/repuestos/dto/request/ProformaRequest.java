package com.repuestos.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

/** Productos y cliente para generar una proforma; fechas e importes se calculan en el servidor. */
@Data
public class ProformaRequest {

    private String codigo;

    @NotNull(message = "El ID del usuario es requerido")
    private Long usuarioId;

    private Long estadoProformaId;

    @NotEmpty(message = "La proforma debe tener al menos un producto")
    @Valid
    private List<DetalleProformaRequest> detalles;
}
