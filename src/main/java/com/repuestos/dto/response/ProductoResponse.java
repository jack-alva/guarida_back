package com.repuestos.dto.response;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

/** Representación de salida de un producto y de sus relaciones. */
@Data
@Builder
public class ProductoResponse {

    private Long idProducto;
    private String nombre;
    private String descripcion;
    private BigDecimal precioVenta;
    private Integer stockActual;
    private Integer stockReservado;
    private String imagenUrl;
    private Long marcaRepuestoId;
    private String marcaRepuestoNombre;
    private String codigo;
    private String categoriaNombre;
    private Long categoriaId;
    private String proveedorNombre;
    private Long proveedorId;
}
