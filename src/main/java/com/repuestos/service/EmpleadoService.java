package com.repuestos.service;

import org.springframework.lang.NonNull;
import com.repuestos.model.Empleado;
import com.repuestos.dto.request.EmpleadoRequest;
import java.util.List;

public interface EmpleadoService {
    List<Empleado> findAll();
    @NonNull Empleado findById(@NonNull Long id);
    /** Crea una ficha solo si el usuario ya tiene el rol TRABAJADOR. */
    Empleado save(EmpleadoRequest request);
    /** Actualiza datos laborales y conserva la relación uno a uno con usuario. */
    Empleado update(@NonNull Long id, EmpleadoRequest request);
    void deleteById(@NonNull Long id);
}
