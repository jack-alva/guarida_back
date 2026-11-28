package com.repuestos.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/** Datos editables para crear o actualizar una categoría. */
@Data
public class CategoriaRequest {

    @NotBlank(message = "El nombre es requerido")
    private String nombre;

    private String descripcion;
}
