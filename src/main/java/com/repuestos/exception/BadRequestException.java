package com.repuestos.exception;

/**
 * Excepción para datos inválidos o duplicados detectados por las reglas del servicio.
 */
public class BadRequestException extends RuntimeException {

    public BadRequestException(String message) {
        super(message);
    }
}
