package com.repuestos.dto.response;

import lombok.Builder;
import lombok.Data;

/** Representación de salida de una categoría. */
@Data
@Builder
public class CategoriaResponse {

    private Long idCategoria;
    private String nombre;
    private String descripcion;
}
