package com.repuestos.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.math.BigDecimal;

/** Datos del cobro presencial; la fecha de pago la asigna MySQL. */
@Data
public class ComprobantePagoRequest {
    @NotNull(message = "El ID de la proforma es requerido")
    private Long proformaId;

    @NotNull(message = "El ID del empleado cajero es requerido")
    private Long empleadoCajeroId;

    @NotNull(message = "El ID del tipo de comprobante es requerido")
    private Long tipoComprobanteId;

    @NotNull(message = "El ID del método de pago es requerido")
    private Long metodoPagoId;

    private String numeroComprobante;

    @NotNull(message = "El monto pagado es requerido")
    @DecimalMin(value = "0.0", inclusive = false, message = "El monto pagado debe ser mayor a 0")
    private BigDecimal montoTotalPagado;
}
