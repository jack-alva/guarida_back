package com.repuestos.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

/** Productos y cliente para generar una proforma; fechas e importes se calculan en el servidor. */
@Data
public class ProformaRequest {

    private String codigo;

    private Long usuarioId;

    private Long estadoProformaId;

    private String vehiculoCliente;

    private String whatsapp;

    @NotEmpty(message = "La proforma debe tener al menos un producto")
    @Valid
    private List<DetalleProformaRequest> detalles;
}
