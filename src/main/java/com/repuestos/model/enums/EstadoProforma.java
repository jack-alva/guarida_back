package com.repuestos.model.enums;

/**
 * Estados posibles para una Proforma/Cotización:
 * - PENDIENTE: Recién creada por el usuario.
 * Estados persistidos en la tabla estado_proforma.
 */
public enum EstadoProforma {
    PENDIENTE,
    PREPARANDO,
    LISTO_PARA_RECOGER,
    ENTREGADO,
    CANCELADO,
    VENCIDO
}
