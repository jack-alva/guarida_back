package com.repuestos.dto.response;

import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/** Representación de salida de un comprobante emitido por un cobro. */
@Data
@Builder
public class ComprobantePagoResponse {
    private Long idComprobante;
    private Long proformaId;
    private String proformaCodigo;
    private Long empleadoCajeroId;
    private String codigoEmpleadoCajero;
    private Long tipoComprobanteId;
    private String tipoComprobanteNombre;
    private Long metodoPagoId;
    private String metodoPagoNombre;
    private String numeroComprobante;
    private LocalDateTime fechaPago;
    private BigDecimal montoTotalPagado;
}
