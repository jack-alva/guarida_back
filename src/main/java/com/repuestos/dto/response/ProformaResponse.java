package com.repuestos.dto.response;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/** Representación de salida de una proforma con sus detalles y fechas de reserva. */
@Data
@Builder
public class ProformaResponse {

    private Long idProforma;
    private String codigo;
    private Long usuarioId;
    private String usuarioNombre;
    private Long estadoProformaId;
    private String estadoProformaNombre;
    private LocalDateTime fechaEmision;
    private LocalDateTime fechaVencimientoReserva;
    private BigDecimal subtotal;
    private BigDecimal igv;
    private BigDecimal total;
    private List<DetalleProformaResponse> detalles;
}
