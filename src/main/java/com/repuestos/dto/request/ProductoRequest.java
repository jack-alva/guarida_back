package com.repuestos.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

/** Datos editables de producto; el stock reservado se gestiona desde las proformas. */
@Data
public class ProductoRequest {

    @NotBlank(message = "El nombre es requerido")
    private String nombre;

    private String descripcion;

    @NotNull(message = "El precio es requerido")
    @DecimalMin(value = "0.0", inclusive = false, message = "El precio debe ser mayor a 0")
    private BigDecimal precioVenta;

    @NotNull(message = "El stock es requerido")
    @Min(value = 0, message = "El stock no puede ser negativo")
    private Integer stockActual;

    private String imagenUrl;

    private String codigo;

    @NotNull(message = "La marca del repuesto es requerida")
    private Long marcaRepuestoId;

    @NotNull(message = "La categoría es requerida")
    private Long categoriaId;

    private Long proveedorId;
}
